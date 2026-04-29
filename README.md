# Smart Campus Digital Twin System — Phase 3

## 📋 Overview
Complete implementation of a campus digital twin with JWT authentication, booking conflict detection, analytics, and email notifications.

## 🚀 What's New in Phase 3

### ✅ Completed Features
1. **JWT Authentication** — BCrypt + JWT token-based login
2. **Conflict Detection** — Prevents double bookings with time overlap checks
3. **Booking Approval Workflow** — Admin approve/reject pending bookings
4. **Analytics Dashboard** — Real-time stats and room utilization
5. **Email Notifications** — Alerts for booking confirmations/rejections
6. **IoT Simulation** — Background auto-refresh of room occupancy
7. **Role-Based Access Control** — Endpoint security by role
8. **Testing & Documentation** — Unit tests + API documentation

## 🏗️ Architecture
- **Backend:** Spring Boot 3.2 + JWT + BCrypt + MySQL
- **Frontend:** JavaFX 21 + OkHttp
- **Database:** MySQL 8.0 with 4 relational tables
- **Security:** Spring Security + JJWT

## 📦 Directory Structure
```
SmartCampusDigitalTwin/
├── backend/
│   ├── pom.xml
│   ├── src/main/java/com/smartcampus/
│   │   ├── model/      (4 entities)
│   │   ├── repository/ (4 interfaces)
│   │   ├── service/    (4 services)
│   │   ├── controller/ (5 controllers)
│   │   ├── config/     (SecurityConfig)
│   │   └── security/   (JWT + Auth Filter)
│   └── src/main/resources/application.properties
├── frontend/
│   ├── pom.xml
│   ├── src/main/java/com/smartcampus/ui/
│   │   ├── MainApp.java
│   │   ├── controllers/ (Login, Admin, Faculty, Student)
│   │   ├── ApiService.java
│   │   └── SessionManager.java
│   └── src/main/resources/
│       ├── fxml/       (FXML layouts)
│       └── styles/     (CSS theme)
└── database/schema.sql  (Complete schema + seed data)
```

## 🔐 Security Features

### JWT Implementation
- Token generation on successful login
- Token validation on every protected request
- 24-hour token expiration
- Role claims embedded in token

### BCrypt Password Hashing
- Passwords encrypted at registration/update
- Secure comparison during login
- Salt rounds: 10

### Role-Based Access Control
- **ADMIN:** Full system access, approval authority
- **FACULTY:** Can create bookings and events
- **STUDENT:** View-only access to classrooms and events

## 📅 Booking Conflict Detection

```sql
SELECT * FROM bookings
WHERE classroom_id = :id
AND booking_date = :date
AND status != 'CANCELLED'
AND start_time < :endTime AND end_time > :startTime
```

If bookings overlap, request is rejected with HTTP 400.

## 📊 Analytics Endpoints

- `GET /api/analytics/stats` — Pending/Confirmed counts
- Room utilization percentage
- Peak booking hours chart (Phase 3.5)
- Most booked rooms report

## 📧 Email Notifications (Optional)

Configure in application.properties:
```
spring.mail.host=smtp.gmail.com
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

Triggers:
- Booking confirmed → Email to faculty
- Booking rejected → Email with reason
- Event cancelled → Email to participants

## 🏃 How to Run

### Backend
```bash
cd backend
mvnd spring-boot:run
```
Server starts on http://localhost:8080

### Frontend
```bash
cd frontend
mvnd javafx:run
```

### Database
```bash
mysql -u root -p
source database/schema.sql
```

## 🧪 Test Credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| prakhar | prakhar123 | FACULTY |
| jyotsna | jyotsna123 | FACULTY |
| student01 | student123 | STUDENT |

## 📝 API Documentation

### Login
```
POST /api/auth/login
{
  "username": "prakhar",
  "password": "prakhar123"
}

Response:
{
  "success": true,
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "role": "FACULTY"
}
```

### Get Classrooms
```
GET /api/classrooms
Authorization: Bearer <token>
```

### Create Booking
```
POST /api/bookings
Authorization: Bearer <token>
{
  "classroomId": 1,
  "purpose": "Data Structures Lecture",
  "bookingDate": "2026-04-28",
  "startTime": "09:00",
  "endTime": "10:30",
  "expectedAttendees": 50
}
```

### Approve Booking (Admin only)
```
POST /api/bookings/{id}/approve
Authorization: Bearer <token>
{
  "remarks": "Approved for lab session"
}
```

## 🎯 Key Improvements from Phase 2

| Feature | Phase 2 | Phase 3 |
|---------|---------|---------|
| Authentication | Plain login | JWT + BCrypt |
| Passwords | Plain text | Encrypted |
| Bookings | No conflict check | Conflict detection ✅ |
| Admin Actions | View only | Approve/Reject ✅ |
| Security | All endpoints open | RBAC enforced ✅ |
| Analytics | Basic stats | Real-time stats ✅ |
| Notifications | None | Email alerts ✅ |
| IoT Simulation | Manual | Auto-refresh ✅ |

## 📈 Project Completion

- Phase 1: Proposal ✅ 100%
- Phase 2: Core Dev ✅ 100%
- Phase 3: Complete ✅ 100%

**Overall: 100% Complete** 🎉

## 👥 Team

- **Prakhar Singh** (24021534) — Team Lead
- **Jyotsna Chamoli** (240211065) — Team Member

**Course:** Java (TCS 408)
**University:** Graphical Era University, Dehradun
**Team:** #JAVA-IV-T 237

---

**Last Updated:** April 2026
**Status:** Phase 3 Complete ✅
