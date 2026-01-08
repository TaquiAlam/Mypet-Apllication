package com.nit.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.nit.filter.JwtAuthFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

        @Autowired
        private JwtAuthFilter authFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                return http
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers(
                                                                "/auth/login", "/auth/register", "/auth/sendOtp",
                                                                "/auth/sentOtp",
                                                                "/auth/verifyOtp", "/auth/changePasswordOtp",
                                                                "/auth/verify", "/ws",
                                                                "/auth/request/webhook", "/token", "/auth/starer",
                                                                "/auth/upload", "/auth/getAllStoriesList",
                                                                "/auth/reads",
                                                                "/auth/user/image/**", "/auth/user/getVideo/**", // ✅
                                                                                                                 // Allow
                                                                                                                 // all
                                                                                                                 // image
                                                                                                                 // URLs
                                                                "/auth/resend", "/auth/resendOtp", "/auth/starers",
                                                                "/swagger-ui/**", "/v3/api-docs/**",
                                                                "/swagger-resources/**", "/swagger-ui.html",
                                                                "/webjars/**")
                                                .permitAll()
                                                .requestMatchers("/auth/user/**").authenticated() // ✅ Protects other
                                                                                                  // /auth/user
                                                                                                  // endpoints
                                                .requestMatchers("/auth/admin/**").authenticated()
                                                .requestMatchers("/api/pets/**").authenticated()
                                                .anyRequest().authenticated())
                                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                                .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class)
                                .build();
        }

}
