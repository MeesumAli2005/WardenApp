package com.example.warden.data.model;

public class Visitor {
    private String id;
    private String name;
    private String phone;
    private String cnic;
    private String requestId;
    private String purpose;
    private String hostName;
    private String hostRole;
    private String date;
    private String startTime;
    private String endTime;
    private String status; // Approved, Pending, Rejected, Expired
    private String entryTime;
    private String exitTime;
    private boolean isInside;
    private boolean isBlacklisted;
    private String eventName;

    public Visitor(String id, String name, String phone, String cnic, String requestId,
                   String purpose, String hostName, String hostRole, String date,
                   String startTime, String endTime, String status) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.cnic = cnic;
        this.requestId = requestId;
        this.purpose = purpose;
        this.hostName = hostName;
        this.hostRole = hostRole;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getCnic() { return cnic; }
    public String getRequestId() { return requestId; }
    public String getPurpose() { return purpose; }
    public String getHostName() { return hostName; }
    public String getHostRole() { return hostRole; }
    public String getDate() { return date; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getStatus() { return status; }
    public String getEntryTime() { return entryTime; }
    public String getExitTime() { return exitTime; }
    public boolean isInside() { return isInside; }
    public boolean isBlacklisted() { return isBlacklisted; }
    public String getEventName() { return eventName; }

    public void setEntryTime(String entryTime) { this.entryTime = entryTime; }
    public void setExitTime(String exitTime) { this.exitTime = exitTime; }
    public void setInside(boolean inside) { isInside = inside; }
    public void setBlacklisted(boolean blacklisted) { isBlacklisted = blacklisted; }
    public void setEventName(String eventName) { this.eventName = eventName; }
    public void setStatus(String status) { this.status = status; }

    public String getInitials() {
        if (name == null || name.isEmpty()) return "?";
        String[] parts = name.split(" ");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return ("" + parts[0].charAt(0)).toUpperCase();
    }
}
