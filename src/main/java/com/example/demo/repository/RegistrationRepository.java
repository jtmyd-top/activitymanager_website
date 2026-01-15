package com.example.demo.repository;

import com.example.demo.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @Date 1/15/2026  7:28 PM
 * @Version 1.0
 */
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}
