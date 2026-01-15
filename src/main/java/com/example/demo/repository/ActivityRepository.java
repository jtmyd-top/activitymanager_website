package com.example.demo.repository;

import com.example.demo.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @Date 1/15/2026  7:27 PM
 * @Version 1.0
 */
public interface ActivityRepository extends JpaRepository<Activity, Long> {
}
