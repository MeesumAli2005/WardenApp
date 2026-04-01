package com.example.warden.data.model;

public class AuditLog {
    private String id;
    private String type; // entry, exit, approval, rejection, blacklist
    private String description;
    private String timestamp;
    private String actor;

    public AuditLog(String id, String type, String description, String timestamp, String actor) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.timestamp = timestamp;
        this.actor = actor;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getTimestamp() { return timestamp; }
    public String getActor() { return actor; }
}
