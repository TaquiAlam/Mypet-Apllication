package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Your OTP Verification Code - MyPet App");
        message.setText(
                "Hello,\n\n" +
                        "Your OTP verification code is: " + otp + "\n\n" +
                        "This code will expire in 5 minutes.\n\n" +
                        "If you did not request this code, please ignore this email.\n\n" +
                        "Best regards,\n" +
                        "MyPet Team");

        mailSender.send(message);
    }

    public void sendVerificationSuccessEmail(String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Email Verified Successfully - MyPet App");
        message.setText(
                "Hello,\n\n" +
                        "Your email has been successfully verified!\n\n" +
                        "You can now access all features of the MyPet application.\n\n" +
                        "Best regards,\n" +
                        "MyPet Team");

        mailSender.send(message);
    }
}
