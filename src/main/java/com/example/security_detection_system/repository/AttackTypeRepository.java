package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.AttackType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttackTypeRepository extends JpaRepository<AttackType, Long> {
}