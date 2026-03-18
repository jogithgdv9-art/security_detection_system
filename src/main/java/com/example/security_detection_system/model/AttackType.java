package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attack_type")
public class AttackType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attackTypeId;

    private String attackName;
    private String description;
    private String severity;

    // getters & setters

    public String getAttackName() {
        return attackName;
    }

    public void setAttackName(String attackName) {
        this.attackName = attackName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }
}