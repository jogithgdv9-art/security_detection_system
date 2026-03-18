package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "response_action")
public class ResponseAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long actionId;

    private String actionType;
    private String description;
    private String executedBy;   // 🔥 ADD THIS FIELD

    // ===== GETTERS & SETTERS =====

    public Long getActionId() {
        return actionId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // 🔥 NEW (THIS FIXES YOUR ERROR)
    public String getExecutedBy() {
        return executedBy;
    }

    public void setExecutedBy(String executedBy) {
        this.executedBy = executedBy;
    }
}