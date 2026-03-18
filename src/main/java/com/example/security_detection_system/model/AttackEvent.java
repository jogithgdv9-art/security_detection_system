package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attack_event")
public class AttackEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    private String attackType;
    private String sourceIp;
    private String status;
    private String username;

    // ===== GETTERS & SETTERS =====

    public Long getEventId() {
        return eventId;
    }

    public String getAttackType() {
        return attackType;
    }

    public void setAttackType(String attackType) {
        this.attackType = attackType;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}