package com.example.security_detection_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detection_engine")
public class DetectionEngine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long engineId;

    private String engineName;
    private String status;
    private String version;

    // ===== GETTERS & SETTERS =====

    public Long getEngineId() {
        return engineId;
    }

    public String getEngineName() {
        return engineName;
    }

    public void setEngineName(String engineName) {
        this.engineName = engineName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}