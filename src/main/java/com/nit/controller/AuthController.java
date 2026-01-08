package com.nit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.AuthRequest;
import com.nit.model.UserInfo;
import com.nit.service.JwtService;
import com.nit.service.UserInfoService;

@RestController
@RequestMapping("/auth")
public class AuthController {

        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtService jwtService;

        @Autowired
        private UserInfoService userInfoService;

        @PostMapping("/register")
        public ResponseEntity<?> register(@RequestBody UserInfo userInfo) {
                try {
                        String result = userInfoService.addUser(userInfo);
                        return ResponseEntity.ok(Map.of("message", result));
                } catch (Exception e) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                        .body(Map.of("error", "User registration failed: " + e.getMessage()));
                }
        }

        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody AuthRequest request) {
                try {
                        Authentication authentication = authenticationManager.authenticate(
                                        new UsernamePasswordAuthenticationToken(
                                                        request.getUsername(),
                                                        request.getPassword()));

                        if (authentication.isAuthenticated()) {
                                String token = jwtService.generateToken(request.getUsername());
                                return ResponseEntity.ok(Map.of("token", token));
                        } else {
                                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                                .body(Map.of("message", "Invalid credentials"));
                        }
                } catch (Exception e) {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                        .body(Map.of("message", "Invalid credentials"));
                }
        }
}
