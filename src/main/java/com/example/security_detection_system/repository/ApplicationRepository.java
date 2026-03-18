package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}