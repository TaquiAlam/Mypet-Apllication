package com.nit.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nit.model.Otp;
import com.nit.model.UserInfo;
import com.nit.repository.OtpRepository;
import com.nit.repository.UserInfoRepository;

@Service
public class OtpService {

	@Autowired
	private OtpRepository otpRepository;

	@Autowired
	private UserInfoRepository userInfoRepository;

	@Autowired
	private EmailService emailService;

	@Value("${otp.expiration.minutes:5}")
	private int otpExpirationMinutes;

	private static final SecureRandom random = new SecureRandom();

	/**
	 * Generate a 6-digit OTP
	 */
	public String generateOtp() {
		int otp = 100000 + random.nextInt(900000); // 6-digit OTP
		return String.valueOf(otp);
	}

	/**
	 * Send OTP to the specified email
	 */
	@Transactional
	public String sendOtp(String email) {
		// Check if user exists with this email
		Optional<UserInfo> userOpt = userInfoRepository.findByEmail(email);
		if (userOpt.isEmpty()) {
			throw new RuntimeException("No user found with email: " + email);
		}

		// Delete any existing OTP for this email
		otpRepository.deleteByEmail(email);

		// Generate new OTP
		String otpCode = generateOtp();
		LocalDateTime expirationTime = LocalDateTime.now().plusMinutes(otpExpirationMinutes);

		// Save OTP to database
		Otp otp = new Otp(email, otpCode, expirationTime);
		otpRepository.save(otp);

		// Send OTP via email
		emailService.sendOtpEmail(email, otpCode);

		return "OTP sent successfully to " + email;
	}

	/**
	 * Verify the OTP entered by user
	 */
	@Transactional
	public String verifyOtp(String email, String otpCode) {
		// Find the latest OTP for this email
		Optional<Otp> otpOpt = otpRepository.findTopByEmailOrderByExpirationTimeDesc(email);

		if (otpOpt.isEmpty()) {
			throw new RuntimeException("No OTP found for email: " + email);
		}

		Otp otp = otpOpt.get();

		// Check if already verified
		if (otp.isVerified()) {
			throw new RuntimeException("OTP already used");
		}

		// Check if expired
		if (otp.isExpired()) {
			throw new RuntimeException("OTP has expired. Please request a new one.");
		}

		// Verify OTP code
		if (!otp.getOtp().equals(otpCode)) {
			throw new RuntimeException("Invalid OTP");
		}

		// Mark OTP as verified
		otp.setVerified(true);
		otpRepository.save(otp);

		// Update user's email verification status
		Optional<UserInfo> userOpt = userInfoRepository.findByEmail(email);
		if (userOpt.isPresent()) {
			UserInfo user = userOpt.get();
			user.setEmailVerified(true);
			userInfoRepository.save(user);
		}

		// Send success email
		emailService.sendVerificationSuccessEmail(email);

		return "Email verified successfully!";
	}

	/**
	 * Resend OTP to email
	 */
	@Transactional
	public String resendOtp(String email) {
		return sendOtp(email);
	}
}
