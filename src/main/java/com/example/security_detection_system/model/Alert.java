package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alert")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "alert_id")
    private Long alertId;

    @Column(name = "alert_type")
    private String alertType;

    @Column(name = "message")
    private String message;

    @Column(name = "status")
    private String status;

    @Column(name = "severity")
    private String severity;

    // Getter for alertId
    public Long getAlertId() {
        return alertId;
    }

    // Setter for alertType
    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    // Getter for alertType
    public String getAlertType() {
        return alertType;
    }

    // Setter for message
    public void setMessage(String message) {
        this.message = message;
    }

    // Getter for message
    public String getMessage() {
        return message;
    }

    // Setter for status
    public void setStatus(String status) {
        this.status = status;
    }

    // Getter for status
    public String getStatus() {
        return status;
    }

    // Setter for severity
    public void setSeverity(String severity) {
        this.severity = severity;
    }

    // Getter for severity
    public String getSeverity() {
        return severity;
    }
}