package com.insecurelab.legacylab.model;

import java.sql.Timestamp;

public class AuditLogEntry {

    private Long id;
    private String level;
    private String message;
    private String details;
    private Timestamp createdAt;

    public AuditLogEntry() {
    }

    public AuditLogEntry(Long id, String level, String message, String details, Timestamp createdAt) {
        this.id = id;
        this.level = level;
        this.message = message;
        this.details = details;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
