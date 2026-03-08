# Campus Gate Access System

## Overview

A security management system designed to streamline visitor entry, credential verification, and entry/exit logging at campus gates. The system serves security guards, faculty, staff, students, and security administrators by providing a centralized platform for managing campus access.



## Team Members

| Roll. No. | Name   |
|--------:|--------|
| 27100130 | Hassan Ahmed |
| 27100134 | Meesum Ali|
| 27100071 | Muneeb Ul Haq|
| 27100141 | Usman Ahmed |
| 27100128 | Umar Iftikhar  |

## Product Backlog

### Authentication

| ID | User Story | Story Points | Risk |
|---|---|---:|---|
| US-01 | As a new user, I want to sign up for an account so that I can access the campus gate system. | 3 | Medium |
| US-02 | As a new user, I want to choose my role during sign up so that my account is linked to the correct dashboard and permissions. | 2 | Medium |
| US-03 | As the system, I want to verify a user’s selected role using their institutional ID so that users cannot register under the wrong role. | 5 | High |
| US-04 | As a registered user, I want to log in using my role and email/ID so that I can access my account securely. | 3 | Medium |
| US-05 | As the system, I want to route each logged-in user to the correct dashboard so that each role sees the right features. | 3 | Medium |
| US-06 | As a user, I want to reset my password if I forget it so that I can regain access to my account. | 3 | Medium |

### Guard Stories

| ID | User Story | Story Points | Risk |
|---|---|---:|---|
| US-07 | As a guard, I want a dashboard that shows visitors today, current occupancy, pending approvals, alerts, and recent activity so that I can manage the gate efficiently. | 3 | Medium |
| US-08 | As a guard, I want the dashboard to work on mobile devices so that I can use it easily at the gate. | 3 | Medium |
| US-09 | As a guard, I want to search for visitors by name, ID, phone number, or request number so that I can quickly locate the correct visitor record. | 3 | Medium |
| US-10 | As a guard, I want to filter visitor records by status so that I can quickly focus on approved, pending, inside-campus, or expired cases. | 2 | Low |
| US-11 | As a guard, I want to view visitor details, host information, approval status, approved time window, and request history so that I can make correct entry decisions. | 5 | Medium |
| US-12 | As a guard, I want to verify a visitor’s identity and approved entry time so that I admit the right person at the right time. | 3 | Medium |
| US-13 | As a guard, I want the system to flag late arrivals and block expired approvals so that invalid entries are not allowed. | 5 | High |
| US-14 | As a guard, I want to log visitor entry so that entry records are stored accurately. | 3 | Medium |
| US-15 | As a guard, I want the system to mark a visitor as currently inside campus after entry so that occupancy stays accurate. | 2 | Low |
| US-16 | As a guard, I want to log visitor exit so that visit records are completed correctly. | 3 | Medium |
| US-17 | As a guard, I want to submit an ad-hoc visitor request for an unregistered visitor so that genuine walk-in visitors can still be handled. | 5 | Medium |
| US-18 | As a guard, I want to view alerts for overstays, urgent cases, and entry issues so that I can respond quickly at the gate. | 5 | Medium |
| US-19 | As a guard, I want to receive a clear blacklist alert when a restricted individual attempts entry so that I can deny entry immediately. | 3 | High |
| US-20 | As the system, I want blacklisted visitors to be denied entry regardless of approval status so that blacklist rules are always enforced. | 3 | High |

### Student Stories

| ID | User Story | Story Points | Risk |
|---|---|---:|---|
| US-21 | As a student, I want a dashboard where I can request a guest pass, view my guests, and read notifications so that I can manage my guest activity in one place. | 3 | Medium |
| US-22 | As a student, I want to request a guest pass so that I can bring a guest onto campus through the proper process. | 5 | Medium |
| US-23 | As the system, I want to limit each student to one active guest at a time so that guest pass misuse is prevented. | 5 | High |
| US-24 | As a student, I want my guest pass to become valid only after approval so that guest entry remains controlled. | 3 | Medium |
| US-25 | As a student, I want to view my current and past guests so that I can track guest status, entry, exit, and past issues. | 3 | Medium |
| US-26 | As a student, I want to receive notifications about approvals, rejections, and overstays so that I stay informed about my guest activity. | 3 | Medium |

### Faculty/Staff Stories

| ID | User Story | Story Points | Risk |
|---|---|---:|---|
| US-27 | As a faculty/staff member, I want a dashboard similar to the student dashboard but with more control so that I can manage visitors more independently. | 3 | Medium |
| US-28 | As a faculty/staff member, I want to submit a visitor request with full visitor details so that my guest can be pre-approved before arrival. | 5 | Medium |
| US-29 | As a faculty/staff member, I want each visitor request to receive a unique request ID so that it can be tracked and referenced later. | 2 | Low |
| US-30 | As a faculty/staff member, I want to track my visitor requests and their statuses so that I know whether they are pending, approved, rejected, or expired. | 3 | Medium |
| US-31 | As a faculty/staff member, I want to request extended visit time for a guest when needed so that longer visits can be handled properly. | 3 | Medium |
| US-32 | As a faculty/staff member, I want to approve or reject ad-hoc visitor requests so that unregistered visitors can be handled responsibly. | 5 | Medium |
| US-33 | As a faculty member, I want to create events with guest lists so that multiple event visitors can be handled efficiently. | 5 | Medium |
| US-34 | As a faculty member, I want guests linked to an event to be bulk approved so that gate processing for events is faster. | 5 | High |
| US-35 | As a faculty/staff member, I want to receive notifications about visitor requests and urgent visitor issues so that I can respond quickly when needed. | 3 | Medium |

### Admin Stories

| ID | User Story | Story Points | Risk |
|---|---|---:|---|
| US-36 | As an admin, I want a dashboard for managing users, role capabilities, and system settings so that I can administer the campus gate system centrally. | 3 | Medium |
| US-37 | As an admin, I want to view and manage system users so that I can keep user accounts accurate and controlled. | 5 | High |
| US-38 | As an admin, I want to assign or change user roles so that each user gets the correct dashboard and permissions. | 5 | High |
| US-39 | As an admin, I want to view the capabilities attached to each role so that role access stays organized and understandable. | 3 | Medium |
| US-40 | As an admin, I want to configure access rules and system settings such as curfew, guest pass duration, limits, and alert timing so that campus policy can be enforced centrally. | 5 | High |
| US-41 | As an admin, I want the system to record visitor-related actions such as requests, approvals, entries, exits, and denials so that activity can be audited later. | 3 | Medium |
| US-42 | As an admin, I want to access audit logs and basic reports so that I can monitor daily activity and investigate issues. | 5 | Medium |
| US-43 | As an admin, I want to monitor unresolved exits and current campus occupancy so that I can identify visitors who may still be on campus. | 3 | Medium |
| US-44 | As an admin, I want to detect guest overstays and notify the responsible host so that overstays can be addressed quickly. | 5 | High |
| US-45 | As an admin, I want first-time overstays to receive a grace period and repeated overstays to trigger restrictions so that overstay handling is fair but enforceable. | 5 | High |
| US-46 | As an admin, I want to add individuals to a temporary or permanent blacklist so that restricted individuals can be prevented from entering campus. | 5 | High |
