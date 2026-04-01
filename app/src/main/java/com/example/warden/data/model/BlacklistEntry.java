package com.example.warden.data.model;

public class BlacklistEntry {
    private String id;
    private String name;
    private String cnic;
    private String reason;
    private String dateAdded;
    private String type; // Permanent, Temporary
    private String expiryDate;
    private boolean active;
    private String removedDate;
    private String removedBy;

    public BlacklistEntry(String id, String name, String cnic, String reason,
                          String dateAdded, String type, boolean active) {
        this.id = id;
        this.name = name;
        this.cnic = cnic;
        this.reason = reason;
        this.dateAdded = dateAdded;
        this.type = type;
        this.active = active;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCnic() { return cnic; }
    public String getReason() { return reason; }
    public String getDateAdded() { return dateAdded; }
    public String getType() { return type; }
    public String getExpiryDate() { return expiryDate; }
    public boolean isActive() { return active; }
    public String getRemovedDate() { return removedDate; }
    public String getRemovedBy() { return removedBy; }

    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
    public void setActive(boolean active) { this.active = active; }
    public void setRemovedDate(String removedDate) { this.removedDate = removedDate; }
    public void setRemovedBy(String removedBy) { this.removedBy = removedBy; }
}
