package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.SecurityRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityRuleRepository extends JpaRepository<SecurityRule, Long> {
}