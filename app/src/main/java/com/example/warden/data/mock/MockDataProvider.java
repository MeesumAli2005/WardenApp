package com.example.warden.data.mock;

import com.example.warden.data.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MockDataProvider {

    private static MockDataProvider instance;
    private final List<Visitor> visitors;
    private final List<AppNotification> notifications;
    private final List<AuditLog> auditLogs;
    private final List<User> users;
    private final List<GuestPass> guestPasses;
    private final List<BlacklistEntry> blacklistEntries;
    private final List<RoleInfo> roles;
    private final List<String> facultyStaff;

    private MockDataProvider() {
        visitors = createVisitors();
        notifications = createNotifications();
        auditLogs = createAuditLogs();
        users = createUsers();
        guestPasses = createGuestPasses();
        blacklistEntries = createBlacklistEntries();
        roles = createRoles();
        facultyStaff = Arrays.asList(
                "Dr. Fatima Malik", "Prof. Imran Hussain", "Dr. Ayesha Siddiqui",
                "Prof. Saad Rehman", "Nadia Jameel", "Rizwan Ahmed"
        );
    }

    public static synchronized MockDataProvider getInstance() {
        if (instance == null) {
            instance = new MockDataProvider();
        }
        return instance;
    }

    public List<Visitor> getVisitors() { return visitors; }
    public List<AppNotification> getNotifications() { return notifications; }
    public List<AuditLog> getAuditLogs() { return auditLogs; }
    public List<User> getUsers() { return users; }
    public List<GuestPass> getGuestPasses() { return guestPasses; }
    public List<BlacklistEntry> getBlacklistEntries() { return blacklistEntries; }
    public List<RoleInfo> getRoles() { return roles; }
    public List<String> getFacultyStaff() { return facultyStaff; }

    public Visitor getVisitorById(String id) {
        for (Visitor v : visitors) {
            if (v.getId().equals(id)) return v;
        }
        return null;
    }

    public int getVisitorsTodayCount() {
        return visitors.size();
    }

    public int getCurrentlyInsideCount() {
        int count = 0;
        for (Visitor v : visitors) {
            if (v.isInside()) count++;
        }
        return count;
    }

    public int getPendingCount() {
        int count = 0;
        for (Visitor v : visitors) {
            if ("Pending".equals(v.getStatus())) count++;
        }
        return count;
    }

    public int getUnreadNotificationCount() {
        int count = 0;
        for (AppNotification n : notifications) {
            if (!n.isRead()) count++;
        }
        return count;
    }

    public List<Visitor> getInsideVisitors() {
        List<Visitor> result = new ArrayList<>();
        for (Visitor v : visitors) {
            if (v.isInside()) result.add(v);
        }
        return result;
    }

    public List<Visitor> filterVisitors(String status) {
        if (status == null || status.equals("All")) return visitors;
        List<Visitor> result = new ArrayList<>();
        for (Visitor v : visitors) {
            if ("Inside Campus".equals(status)) {
                if (v.isInside()) result.add(v);
            } else if (v.getStatus().equals(status)) {
                result.add(v);
            }
        }
        return result;
    }

    public List<Visitor> searchVisitors(String query) {
        if (query == null || query.isEmpty()) return visitors;
        String lowerQuery = query.toLowerCase();
        List<Visitor> result = new ArrayList<>();
        for (Visitor v : visitors) {
            if (v.getName().toLowerCase().contains(lowerQuery)
                    || v.getRequestId().toLowerCase().contains(lowerQuery)
                    || v.getPhone().contains(query)) {
                result.add(v);
            }
        }
        return result;
    }

    public List<GuestPass> getActiveGuestPasses() {
        List<GuestPass> result = new ArrayList<>();
        for (GuestPass gp : guestPasses) {
            if ("Active".equals(gp.getStatus()) || "Approved".equals(gp.getStatus())
                    || "Pending".equals(gp.getStatus())) {
                result.add(gp);
            }
        }
        return result;
    }

    public List<GuestPass> getPastGuestPasses() {
        List<GuestPass> result = new ArrayList<>();
        for (GuestPass gp : guestPasses) {
            if ("Expired".equals(gp.getStatus()) || "Rejected".equals(gp.getStatus())) {
                result.add(gp);
            }
        }
        return result;
    }

    public List<BlacklistEntry> getActiveBlacklistEntries() {
        List<BlacklistEntry> result = new ArrayList<>();
        for (BlacklistEntry e : blacklistEntries) {
            if (e.isActive()) result.add(e);
        }
        return result;
    }

    public List<BlacklistEntry> getRemovedBlacklistEntries() {
        List<BlacklistEntry> result = new ArrayList<>();
        for (BlacklistEntry e : blacklistEntries) {
            if (!e.isActive()) result.add(e);
        }
        return result;
    }

    public List<Visitor> getOverstayingVisitors() {
        List<Visitor> result = new ArrayList<>();
        for (Visitor v : visitors) {
            if (v.isInside() && v.getEntryTime() != null) {
                result.add(v);
            }
        }
        // Return subset to simulate overstay (first 2 inside visitors)
        if (result.size() > 2) return result.subList(0, 2);
        return result;
    }

    // --- Factory methods ---

    private List<Visitor> createVisitors() {
        List<Visitor> list = new ArrayList<>();

        Visitor v1 = new Visitor("1", "Ahmed Raza", "+92-300-1234567", "35202-1234567-8",
                "REQ-2026-0451", "Academic Meeting", "Dr. Fatima Malik", "Faculty",
                "2026-03-06", "10:00 AM", "2:00 PM", "Approved");
        v1.setEntryTime("10:15 AM");
        v1.setInside(true);
        list.add(v1);

        Visitor v2 = new Visitor("2", "Usman Khan", "+92-321-9876543", "35201-7654321-9",
                "REQ-2026-0452", "Document Submission", "Prof. Imran Hussain", "Faculty",
                "2026-03-06", "11:00 AM", "1:00 PM", "Pending");
        list.add(v2);

        Visitor v3 = new Visitor("3", "Sana Tariq", "+92-333-4567890", "35203-4567890-1",
                "REQ-2026-0453", "Campus Tour", "Bilal Ahmad", "Student",
                "2026-03-06", "9:00 AM", "12:00 PM", "Approved");
        v3.setEntryTime("9:05 AM");
        v3.setExitTime("11:45 AM");
        v3.setInside(false);
        list.add(v3);

        Visitor v4 = new Visitor("4", "Farhan Saeed", "+92-345-6789012", "35204-6789012-3",
                "REQ-2026-0454", "Job Interview", "Dr. Ayesha Siddiqui", "Faculty",
                "2026-03-05", "2:00 PM", "4:00 PM", "Expired");
        v4.setEntryTime("2:10 PM");
        v4.setExitTime("3:55 PM");
        v4.setInside(false);
        list.add(v4);

        Visitor v5 = new Visitor("5", "Zainab Noor", "+92-312-3456789", "35205-3456789-4",
                "REQ-2026-0455", "Conference Attendance", "Prof. Saad Rehman", "Faculty",
                "2026-03-06", "8:00 AM", "5:00 PM", "Approved");
        v5.setEntryTime("8:20 AM");
        v5.setInside(true);
        v5.setEventName("CS Research Symposium");
        list.add(v5);

        Visitor v6 = new Visitor("6", "Hamza Ali", "+92-301-2345678", "35206-2345678-5",
                "REQ-2026-0456", "Library Access", "Nadia Jameel", "Staff",
                "2026-03-06", "10:00 AM", "3:00 PM", "Rejected");
        list.add(v6);

        Visitor v7 = new Visitor("7", "Maryam Bibi", "+92-344-5678901", "35207-5678901-6",
                "REQ-2026-0457", "Parent Visit", "Hira Shahid", "Student",
                "2026-03-06", "1:00 PM", "4:00 PM", "Approved");
        v7.setEntryTime("1:05 PM");
        v7.setInside(true);
        list.add(v7);

        Visitor v8 = new Visitor("8", "Tariq Mehmood", "+92-322-6789012", "35208-6789012-7",
                "REQ-2026-0458", "Equipment Delivery", "Rizwan Ahmed", "Staff",
                "2026-03-06", "9:00 AM", "10:00 AM", "Approved");
        v8.setEntryTime("9:00 AM");
        v8.setInside(true);
        list.add(v8);

        return list;
    }

    private List<AppNotification> createNotifications() {
        List<AppNotification> list = new ArrayList<>();
        list.add(new AppNotification("1", "approval", "Guest pass approved",
                "Your guest pass for Sana Tariq has been approved by Dr. Fatima Malik.",
                "10 min ago", false));
        list.add(new AppNotification("2", "overstay", "Your guest has overstayed",
                "Maryam Bibi was expected to depart at 4:00 PM. Please coordinate with security.",
                "25 min ago", false));
        list.add(new AppNotification("3", "rejection", "Guest pass rejected",
                "Your request for Hamza Ali has been rejected. Reason: Insufficient documentation.",
                "1 hour ago", true));
        list.add(new AppNotification("4", "info", "Ad-hoc visitor approved",
                "Farhan Saeed has been approved for entry by Prof. Imran Hussain.",
                "2 hours ago", true));
        list.add(new AppNotification("5", "blacklist", "Blacklist alert triggered",
                "A blacklisted individual (Nadeem Iqbal) attempted gate entry at Main Gate.",
                "3 hours ago", true));
        return list;
    }

    private List<AuditLog> createAuditLogs() {
        List<AuditLog> list = new ArrayList<>();
        list.add(new AuditLog("1", "entry", "Guard Ali logged entry for Visitor Ahmed Raza",
                "2026-03-06 10:15 AM", "Ali Hassan (Guard)"));
        list.add(new AuditLog("2", "approval", "Dr. Fatima Malik approved visitor Ahmed Raza",
                "2026-03-06 09:45 AM", "Dr. Fatima Malik"));
        list.add(new AuditLog("3", "entry", "Guard Ali logged entry for Visitor Zainab Noor",
                "2026-03-06 08:20 AM", "Ali Hassan (Guard)"));
        list.add(new AuditLog("4", "exit", "Guard Bilal logged exit for Visitor Sana Tariq",
                "2026-03-06 11:45 AM", "Bilal Raza (Guard)"));
        list.add(new AuditLog("5", "rejection", "Nadia Jameel rejected visitor Hamza Ali",
                "2026-03-06 10:30 AM", "Nadia Jameel"));
        list.add(new AuditLog("6", "entry", "Guard Ali logged entry for Visitor Maryam Bibi",
                "2026-03-06 01:05 PM", "Ali Hassan (Guard)"));
        list.add(new AuditLog("7", "entry", "Guard Bilal logged entry for Visitor Tariq Mehmood",
                "2026-03-06 09:00 AM", "Bilal Raza (Guard)"));
        list.add(new AuditLog("8", "blacklist", "Admin blocked entry for Nadeem Iqbal (blacklisted)",
                "2026-03-06 07:30 AM", "System"));
        list.add(new AuditLog("9", "exit", "Guard Ali logged exit for Visitor Farhan Saeed",
                "2026-03-05 03:55 PM", "Ali Hassan (Guard)"));
        list.add(new AuditLog("10", "approval", "Prof. Saad Rehman approved event guests for CS Research Symposium",
                "2026-03-05 04:00 PM", "Prof. Saad Rehman"));
        return list;
    }

    private List<User> createUsers() {
        List<User> list = new ArrayList<>();
        list.add(new User("1", "Ali Hassan", "ali.hassan@campus.edu.pk", "+92-300-1111111", "Security Guard", true));
        list.add(new User("2", "Bilal Raza", "bilal.raza@campus.edu.pk", "+92-301-2222222", "Security Guard", true));
        list.add(new User("3", "Dr. Fatima Malik", "fatima.malik@campus.edu.pk", "+92-333-3333333", "Faculty", true));
        list.add(new User("4", "Prof. Imran Hussain", "imran.hussain@campus.edu.pk", "+92-321-4444444", "Faculty", true));
        list.add(new User("5", "Nadia Jameel", "nadia.jameel@campus.edu.pk", "+92-312-5555555", "Staff", true));
        list.add(new User("6", "Hira Shahid", "hira.shahid@campus.edu.pk", "+92-345-6666666", "Student", true));
        list.add(new User("7", "Bilal Ahmad", "bilal.ahmad@campus.edu.pk", "+92-344-7777777", "Student", true));
        list.add(new User("8", "Rizwan Ahmed", "rizwan.ahmed@campus.edu.pk", "+92-322-8888888", "Staff", false));
        list.add(new User("9", "Kamran Yousaf", "kamran.yousaf@campus.edu.pk", "+92-300-9999999", "Security Admin", true));
        list.add(new User("10", "Amina Batool", "amina.batool@campus.edu.pk", "+92-333-0000000", "System Admin", true));
        return list;
    }

    private List<GuestPass> createGuestPasses() {
        List<GuestPass> list = new ArrayList<>();

        GuestPass gp1 = new GuestPass("GP-2026-0101", "Sana Tariq", "+92-333-4567890",
                "Friend", "2026-03-06", "9:00 AM", "12:00 PM", "Active");
        gp1.setEntryTime("9:05 AM");
        list.add(gp1);

        GuestPass gp2 = new GuestPass("GP-2026-0098", "Maryam Bibi", "+92-344-5678901",
                "Family", "2026-03-05", "1:00 PM", "4:00 PM", "Expired");
        gp2.setEntryTime("1:05 PM");
        gp2.setExitTime("4:30 PM");
        gp2.setOverstay(true);
        list.add(gp2);

        GuestPass gp3 = new GuestPass("GP-2026-0095", "Kamran Shah", "+92-301-8765432",
                "Friend", "2026-03-04", "2:00 PM", "5:00 PM", "Expired");
        gp3.setEntryTime("2:10 PM");
        gp3.setExitTime("4:50 PM");
        list.add(gp3);

        return list;
    }

    private List<BlacklistEntry> createBlacklistEntries() {
        List<BlacklistEntry> list = new ArrayList<>();

        BlacklistEntry b1 = new BlacklistEntry("1", "Nadeem Iqbal", "35209-8765432-1",
                "Unauthorized entry attempt and threatening behavior towards security staff",
                "2026-02-15", "Permanent", true);
        list.add(b1);

        BlacklistEntry b2 = new BlacklistEntry("2", "Sajid Mehmood", "35210-1234567-2",
                "Theft of campus property reported by administration",
                "2026-01-20", "Temporary", true);
        b2.setExpiryDate("2026-06-20");
        list.add(b2);

        BlacklistEntry b3 = new BlacklistEntry("3", "Rashid Minhas", "35211-9876543-3",
                "Trespassing after hours — second offense",
                "2025-11-10", "Temporary", false);
        b3.setExpiryDate("2026-02-10");
        b3.setRemovedDate("2026-02-10");
        b3.setRemovedBy("Kamran Yousaf");
        list.add(b3);

        return list;
    }

    private List<RoleInfo> createRoles() {
        List<RoleInfo> list = new ArrayList<>();
        list.add(new RoleInfo("Security Guard", "Gate entry/exit management and visitor verification", 2,
                Arrays.asList("View Visitors", "Log Entry", "Log Exit", "Search", "View Alerts", "Ad-hoc Requests")));
        list.add(new RoleInfo("Student", "Guest pass requests and tracking", 2,
                Arrays.asList("Request Guest Pass", "View Own Guests", "Receive Notifications")));
        list.add(new RoleInfo("Faculty", "Visitor request and approval management", 2,
                Arrays.asList("Request Visitor", "Track Requests", "Approve/Reject Visitors", "Create Events")));
        list.add(new RoleInfo("Staff", "Visitor request management", 2,
                Arrays.asList("Request Visitor", "Track Requests", "Sponsor Guests")));
        list.add(new RoleInfo("Security Admin", "System administration and security policy management", 1,
                Arrays.asList("Manage Users", "Manage Roles", "System Settings", "Audit Logs", "Reports", "Blacklist", "Occupancy")));
        list.add(new RoleInfo("System Admin", "Full system access", 1,
                Arrays.asList("All Permissions", "Export Data", "Manage Admins")));
        return list;
    }
}
