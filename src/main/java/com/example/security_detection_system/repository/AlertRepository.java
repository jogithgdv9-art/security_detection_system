package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}