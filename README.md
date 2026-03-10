# Project Documentation

## Table of Contents
- [Team Information](#team-information)



- [Product Backlog](#product-backlog)



- [CRC Diagram](#crc-diagram)



- [Storyboard](#storyboard)

---

## Team Information
- **Team Name:** warden

| Name | Roll Number | GitHub ID |
|------|-------------|-----------|
| Hassan Ahmed | 27100130 | HASSANAHMED2004 |
| Usman Ahmed | 27100141 | jaja-ganj |
| Meesum Ali | 27100136 | MeesumAli2005 |
| Umar Iftikhar | 27100128 | umarifti |
| Muneeb Ul Haq | 27100071 | Schlawg-code |


---



# Product Backlog

## System Stories

| ID | User Story | Story Points | Risk | Checkpoint Target |
|----|------------|--------------|------|-------------------|
| US-01 | As a campus gate system user, I want to log in securely so that I can access the system safely. | 3 | Medium | Before Halfway Checkpoint |
| US-02 | As the system, I want to restrict each feature based on assigned role permissions so that users only access actions allowed for their role. | 5 | High | Before Halfway Checkpoint |
| US-03 | As the system, I want to verify a visitor’s identity and ensure the approved entry time window is valid so that only authorized visitors can enter campus. | 5 | Medium | Before Halfway Checkpoint |
| US-04 | As the system, I want to alert guards when a restricted individual attempts entry and deny entry regardless of approval status so that blacklist rules are always enforced. | 5 | High | Before Halfway Checkpoint |
| US-05 | As the system, I want every visitor-related action (requests, approvals, gate approvals, entries, exits, denials) to be recorded in audit logs so that accountability is maintained. | 5 | Medium | Before Halfway Checkpoint |
| US-06 | As the system, I want to detect when a guest remains on campus beyond the approved time so that overstays are identified automatically. | 5 | Medium | After Halfway Checkpoint |
| US-07 | As the system, I want to notify the responsible student or staff member when their guest overstays so that they can respond promptly. | 3 | Low | After Halfway Checkpoint |

---

## Security Guard Stories

| ID | User Story | Story Points | Risk | Checkpoint Target |
|----|------------|--------------|------|-------------------|
| US-08 | As a security guard, I want a mobile-friendly dashboard that shows visitor approval statuses, pending cases, alerts, and current gate activity so that I can manage entry efficiently at the gate. | 5 | Medium | Before Halfway Checkpoint |
| US-09 | As a security guard, I want to search for a visitor by name, ID, phone number, or request number so that I can quickly find the correct visitor record. | 3 | Low | Before Halfway Checkpoint |
| US-10 | As a security guard, I want to view visitor details, approval status, approved entry time, and previous visit history so that I can make an accurate entry decision. | 3 | Medium | Before Halfway Checkpoint |
| US-11 | As a security guard, I want to log a visitor’s entry time and have the system mark them as “Inside Campus” so that entry records and occupancy remain accurate. | 3 | Low | Before Halfway Checkpoint |
| US-12 | As a security guard, I want to log a visitor’s exit time so that the visit record is completed correctly. | 2 | Low | Before Halfway Checkpoint |
| US-13 | As a security guard, I want to review and approve an ad-hoc guest at the gate when a student or staff sponsor is present, documents are valid, and the guest is not blacklisted so that legitimate walk-in guests can enter safely. | 8 | High | After Halfway Checkpoint |
| US-14 | As a security guard, I want to verify an event guest’s identification at the gate and mark them as approved for entry so that only valid event guests are admitted. | 5 | Medium | After Halfway Checkpoint |

---

## Student Stories

| ID | User Story | Story Points | Risk | Checkpoint Target |
|----|------------|--------------|------|-------------------|
| US-15 | As a student, I want to request one guest pass at a time that becomes valid only after approval so that I can invite a guest through the proper campus process. | 5 | Medium | Before Halfway Checkpoint |
| US-16 | As a student, I want to view my guest history so that I can track my current and past guest activity. | 3 | Low | After Halfway Checkpoint |
| US-17 | As a student, I want to receive notifications about guest approvals, rejections, and overstays so that I stay informed about my guest activity. | 5 | Medium | After Halfway Checkpoint |

---

## Faculty / Staff Stories

| ID | User Story | Story Points | Risk | Checkpoint Target |
|----|------------|--------------|------|-------------------|
| US-18 | As a faculty/staff member, I want to submit a visitor request with the visitor’s name, contact details, purpose of visit, and visit date/time and receive a unique request ID so that my visitor can be tracked before arrival. | 5 | Medium | Before Halfway Checkpoint |
| US-19 | As a faculty/staff member, I want to track my visitor request status as Pending, Approved, Rejected, or Expired so that I know the outcome of each request. | 3 | Low | Before Halfway Checkpoint |
| US-20 | As a faculty/staff member, I want to sponsor or bring a guest to the gate for review so that the guest can be considered for entry through the proper approval process. | 3 | Low | After Halfway Checkpoint |
| US-21 | As a faculty/staff member, I want to request extended visit time for a guest so that longer visits can be accommodated when justified. | 3 | Medium | After Halfway Checkpoint |

---

## Security Administrator Stories

| ID | User Story | Story Points | Risk | Checkpoint Target |
|----|------------|--------------|------|-------------------|
| US-22 | As a security administrator, I want to manage user accounts and assign users to system roles so that each user belongs to the correct role. | 5 | High | Before Halfway Checkpoint |
| US-23 | As a security administrator, I want to configure role permissions and system settings such as curfew, guest limits, and approval rules so that the system enforces campus access policies. | 5 | High | Before Halfway Checkpoint |
| US-24 | As a security administrator, I want only authorized administrators to have access to audit logs so that sensitive visitor records remain protected. | 3 | Medium | Before Halfway Checkpoint |
| US-25 | As a security administrator, I want to approve or reject visitor requests submitted before arrival or escalated by guards so that exceptional or unresolved cases can be handled under administrative control. | 5 | Medium | Before Halfway Checkpoint |
| US-26 | As a security administrator, I want to create an event with its name, date, time, and guest list so that event visitors can be organized for bulk entry. | 5 | Medium | After Halfway Checkpoint |
| US-27 | As a security administrator, I want to bulk approve all guests associated with an event so that event access can be managed efficiently. | 5 | Medium | After Halfway Checkpoint |
| US-28 | As a security administrator, I want to generate reports such as daily visitors and current visitors so that I can monitor campus access activity. | 3 | Low | After Halfway Checkpoint |
| US-29 | As a security administrator, I want the system to flag visitors without a recorded exit and show current campus occupancy so that unresolved gate records can be identified quickly. | 3 | Medium | After Halfway Checkpoint |
| US-30 | As a security administrator, I want first-time overstays to receive a grace period and repeated overstays to trigger restrictions so that overstay handling is fair but enforceable. | 5 | High | After Halfway Checkpoint |
| US-31 | As a security administrator, I want to add individuals to a blacklist as temporary or permanent entries so that restricted individuals can be controlled according to severity. | 5 | High | After Halfway Checkpoint |

---


# CRC Diagram

![Project Screenshot](images/updated_crc.png)

# Storyboard
## Security Guard
<img width="322" height="695" alt="Screenshot 2026-03-10 at 3 29 20 PM" src="https://github.com/user-attachments/assets/607cddfb-89f3-4934-9872-e2d36e01e10b" />
<img width="320" height="709" alt="Screenshot 2026-03-10 at 3 29 27 PM" src="https://github.com/user-attachments/assets/be091824-41a2-4f08-99e3-8386c8c622fc" />
<img width="324" height="693" alt="Screenshot 2026-03-10 at 3 29 34 PM" src="https://github.com/user-attachments/assets/9c8600fa-3dcf-4f8d-ae41-49cc1d288b34" />
<img width="320" height="691" alt="Screenshot 2026-03-10 at 3 29 45 PM" src="https://github.com/user-attachments/assets/486c149f-5f41-4245-8547-16cdbead1cb8" />
<img width="322" height="695" alt="Screenshot 2026-03-10 at 3 29 53 PM" src="https://github.com/user-attachments/assets/1e6110d0-f373-4bc8-9be0-8d3c02a79197" />
<img width="321" height="691" alt="Screenshot 2026-03-10 at 3 30 01 PM" src="https://github.com/user-attachments/assets/260e722d-b6db-4733-a361-e3618653938e" />
<img width="320" height="690" alt="Screenshot 2026-03-10 at 3 30 16 PM" src="https://github.com/user-attachments/assets/f05aa52b-a21f-45e5-add9-c4c835663308" />
<img width="322" height="699" alt="Screenshot 2026-03-10 at 3 44 29 PM" src="https://github.com/user-attachments/assets/09213675-0a9b-419b-b049-0045a31f76d6" />
<img width="309" height="669" alt="Screenshot 2026-03-10 at 4 01 45 PM" src="https://github.com/user-attachments/assets/7ec3274c-b70b-49a5-8415-a9dec35673ab" />










## Student
<img width="307" height="660" alt="Screenshot 2026-03-10 at 3 42 26 PM" src="https://github.com/user-attachments/assets/dd728652-0054-482b-83eb-9b6315dbd815" />
<img width="305" height="660" alt="Screenshot 2026-03-10 at 3 42 36 PM" src="https://github.com/user-attachments/assets/de3e210a-ba47-41b4-917a-cfb8d9c6c521" />
<img width="306" height="599" alt="Screenshot 2026-03-10 at 3 42 44 PM" src="https://github.com/user-attachments/assets/fe552031-c798-40b7-920f-6972aaaaf61b" />
<img width="308" height="598" alt="Screenshot 2026-03-10 at 3 42 53 PM" src="https://github.com/user-attachments/assets/65b731df-e02e-42e5-989e-2624eb551c90" />

## Security Admin
<img width="323" height="703" alt="Screenshot 2026-03-10 at 3 33 50 PM" src="https://github.com/user-attachments/assets/bbf97e30-6c10-401c-9d8a-28271724f85d" />
<img width="325" height="700" alt="Screenshot 2026-03-10 at 3 34 03 PM" src="https://github.com/user-attachments/assets/83b60e9d-dd18-4734-84e2-df625b5ec9e2" />
<img width="324" height="702" alt="Screenshot 2026-03-10 at 3 34 12 PM" src="https://github.com/user-attachments/assets/6cfefef7-3409-4d63-b46e-86b46b334814" />
<img width="326" height="703" alt="Screenshot 2026-03-10 at 3 34 25 PM" src="https://github.com/user-attachments/assets/9a8c3d18-5d85-4e4e-8e39-e4a2236fb87a" />
<img width="323" height="704" alt="Screenshot 2026-03-10 at 3 34 34 PM" src="https://github.com/user-attachments/assets/2ac4b9e2-76a7-430d-8beb-3a284858e827" />
<img width="323" height="701" alt="Screenshot 2026-03-10 at 3 34 50 PM" src="https://github.com/user-attachments/assets/8c48f144-4974-46e9-9780-bd8693366761" />
<img width="316" height="687" alt="Screenshot 2026-03-10 at 3 46 07 PM" src="https://github.com/user-attachments/assets/0ff75005-44f8-497d-a1b0-c929ec694df9" />
<img width="326" height="708" alt="Screenshot 2026-03-10 at 4 08 48 PM" src="https://github.com/user-attachments/assets/0d11435a-25d1-4a17-8fa4-7906cd89458e" />

## Staff
<img width="314" height="676" alt="Screenshot 2026-03-10 at 3 31 45 PM" src="https://github.com/user-attachments/assets/a5bb9d8e-938d-4b5d-a317-7dd76352f203" />
<img width="315" height="676" alt="Screenshot 2026-03-10 at 3 31 54 PM" src="https://github.com/user-attachments/assets/5b5a54b4-62ed-4639-8a8a-4323fb08c44c" />
<img width="312" height="678" alt="Screenshot 2026-03-10 at 3 32 04 PM" src="https://github.com/user-attachments/assets/9a520dd7-6083-4e45-a0db-dbc3cafded43" />
<img width="311" height="675" alt="Screenshot 2026-03-10 at 3 32 12 PM" src="https://github.com/user-attachments/assets/1bd387ee-85f9-49e1-8496-73b73c23dd6f" />
<img width="318" height="691" alt="Screenshot 2026-03-10 at 4 15 18 PM" src="https://github.com/user-attachments/assets/fb894a3c-03dc-4c2a-85c6-7ad245e48468" />

## System admin
<img width="316" height="683" alt="Screenshot 2026-03-10 at 3 35 12 PM" src="https://github.com/user-attachments/assets/71e8b7f2-8f8f-44fe-bf41-e0021ec79ee2" />
<img width="317" height="688" alt="Screenshot 2026-03-10 at 3 35 21 PM" src="https://github.com/user-attachments/assets/527f4911-32f4-4013-96b4-e46be7a92f50" />
<img width="320" height="686" alt="Screenshot 2026-03-10 at 3 35 29 PM" src="https://github.com/user-attachments/assets/22a972d2-1d2e-4134-b480-21ec53ab0771" />
<img width="319" height="688" alt="Screenshot 2026-03-10 at 3 35 36 PM" src="https://github.com/user-attachments/assets/4c296d51-5584-41c6-9e16-f7e159b350c1" />
<img width="332" height="718" alt="Screenshot 2026-03-10 at 3 40 08 PM" src="https://github.com/user-attachments/assets/55bba4c3-eb00-4e57-8ecb-1278e0b1b2dc" />

## Flow
<img width="931" height="902" alt="image" src="https://github.com/user-attachments/assets/dfc59d4e-cf2d-411c-a623-e00116993652" />
<img width="1122" height="649" alt="Screenshot 2026-03-10 at 4 44 44 PM" src="https://github.com/user-attachments/assets/bf453361-d1a5-41eb-a858-1211d08a3e12" />
<img width="1190" height="435" alt="Screenshot 2026-03-10 at 4 45 05 PM" src="https://github.com/user-attachments/assets/e57a6a80-426c-4098-b92f-94885c8b9015" />
<img width="1190" height="382" alt="Screenshot 2026-03-10 at 4 45 17 PM" src="https://github.com/user-attachments/assets/b8a6130d-0b00-4800-bbca-3f1718886d3f" />


<img width="1180" height="235" alt="Screenshot 2026-03-10 at 4 40 27 PM" src="https://github.com/user-attachments/assets/6a194c63-77bd-4d03-9749-37e167024bd7" />
<img width="933" height="662" alt="Screenshot 2026-03-10 at 4 39 59 PM" src="https://github.com/user-attachments/assets/102e4230-e21c-46f4-bab3-250c2f343e68" />




## Figma Link
https://www.figma.com/design/5KxusqgUK9ySqS7yB6v9xH/warden_figma?node-id=0-1&t=umr4i3xC7Kf5san2-1
