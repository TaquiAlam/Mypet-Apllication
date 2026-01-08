package com.nit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.model.Otp;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {

    Optional<Otp> findByEmailAndVerifiedFalse(String email);

    Optional<Otp> findTopByEmailOrderByExpirationTimeDesc(String email);

    void deleteByEmail(String email);
}
