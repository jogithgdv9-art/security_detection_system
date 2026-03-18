package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.DetectionEngine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetectionEngineRepository extends JpaRepository<DetectionEngine, Long> {
}