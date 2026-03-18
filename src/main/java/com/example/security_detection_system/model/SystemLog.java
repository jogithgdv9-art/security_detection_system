package com.example.security_detection_system.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "system_log")
public class SystemLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    private String message;

    private String level;   // INFO, ERROR

    private String logLevel; // optional (same as level)

    private LocalDateTime logTime;

    // ===== GETTERS & SETTERS =====

    public Long getLogId() {
        return logId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
        this.logLevel = level; // keep both synced
    }

    public String getLogLevel() {
        return logLevel;
    }

    public LocalDateTime getLogTime() {
        return logTime;
    }

    public void setLogTime(LocalDateTime logTime) {
        this.logTime = logTime;
    }
}