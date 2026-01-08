package com.nit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.service.OtpService;

@RestController
@RequestMapping("/auth")
public class OtpController {

	@Autowired
	private OtpService otpService;

	/**
	 * Send OTP to email for verification
	 * Request body: { "email": "user@example.com" }
	 */
	@PostMapping("/sendOtp")
	public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> request) {
		try {
			String email = request.get("email");
			if (email == null || email.isEmpty()) {
				return ResponseEntity.badRequest()
						.body(Map.of("error", "Email is required"));
			}

			String result = otpService.sendOtp(email);
			return ResponseEntity.ok(Map.of("message", result));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(Map.of("error", e.getMessage()));
		}
	}

	/**
	 * Verify OTP entered by user
	 * Request body: { "email": "user@example.com", "otp": "123456" }
	 */
	@PostMapping("/verifyOtp")
	public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> request) {
		try {
			String email = request.get("email");
			String otp = request.get("otp");

			if (email == null || email.isEmpty()) {
				return ResponseEntity.badRequest()
						.body(Map.of("error", "Email is required"));
			}
			if (otp == null || otp.isEmpty()) {
				return ResponseEntity.badRequest()
						.body(Map.of("error", "OTP is required"));
			}

			String result = otpService.verifyOtp(email, otp);
			return ResponseEntity.ok(Map.of("message", result));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(Map.of("error", e.getMessage()));
		}
	}

	/**
	 * Resend OTP to email
	 * Request body: { "email": "user@example.com" }
	 */
	@PostMapping("/resendOtp")
	public ResponseEntity<?> resendOtp(@RequestBody Map<String, String> request) {
		try {
			String email = request.get("email");
			if (email == null || email.isEmpty()) {
				return ResponseEntity.badRequest()
						.body(Map.of("error", "Email is required"));
			}

			String result = otpService.resendOtp(email);
			return ResponseEntity.ok(Map.of("message", result));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(Map.of("error", e.getMessage()));
		}
	}
}
