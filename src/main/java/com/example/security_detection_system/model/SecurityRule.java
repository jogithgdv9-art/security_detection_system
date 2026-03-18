package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "security_rule")
public class SecurityRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ruleId;

    private String ruleName;
    private String ruleType;
    private String status;

    public String getRuleName() {
        return ruleName;
    }

    public String getRuleType() {
        return ruleType;
    }

    public String getStatus() {
        return status;
    }
}