package com.example.security_detection_system.repository;

import com.example.security_detection_system.model.AttackEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttackEventRepository extends JpaRepository<AttackEvent, Long> {
}