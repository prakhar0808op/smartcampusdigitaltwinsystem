CREATE DATABASE IF NOT EXISTS smart_campus_db;
USE smart_campus_db;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    role ENUM('ADMIN','FACULTY','STUDENT') NOT NULL,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE classrooms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(20) NOT NULL UNIQUE,
    room_name VARCHAR(100) NOT NULL,
    room_type ENUM('CLASSROOM','LABORATORY','SEMINAR_HALL','CONFERENCE_ROOM'),
    capacity INT NOT NULL,
    current_occupancy INT DEFAULT 0,
    status ENUM('AVAILABLE','OCCUPIED','BOOKED','UNDER_MAINTENANCE'),
    building VARCHAR(50),
    floor INT DEFAULT 0,
    description VARCHAR(300),
    has_projector BOOLEAN DEFAULT FALSE,
    has_ac BOOLEAN DEFAULT FALSE,
    has_computers BOOLEAN DEFAULT FALSE
);

CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    classroom_id BIGINT NOT NULL,
    booked_by_id BIGINT NOT NULL,
    purpose VARCHAR(150) NOT NULL,
    booking_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    expected_attendees INT NOT NULL,
    status ENUM('PENDING','CONFIRMED','CANCELLED','COMPLETED'),
    remarks VARCHAR(300),
    admin_remarks VARCHAR(300),
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id) ON DELETE CASCADE,
    FOREIGN KEY (booked_by_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_name VARCHAR(150) NOT NULL,
    description VARCHAR(500),
    classroom_id BIGINT,
    organizer_id BIGINT NOT NULL,
    event_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    expected_participants INT DEFAULT 0,
    event_type ENUM('LECTURE','SEMINAR','WORKSHOP','EXAM','CULTURAL','SPORTS','OTHER'),
    event_status ENUM('UPCOMING','ONGOING','COMPLETED','CANCELLED'),
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id) ON DELETE SET NULL,
    FOREIGN KEY (organizer_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Seed Data
INSERT INTO users VALUES
(1, 'admin', '$2a$10$slYQmyNdGzin7olVahuUUu3W7lzwKu6FaP3FN/Hn5YYy9.4NhVVvS', 'Campus Administrator', 'admin@geu.ac.in', 'ADMIN', TRUE),
(2, 'prakhar', '$2a$10$3W3qV0S.ZN1jxM7K.kG9tO2aB4C5d6E7f8G9H0I1J2K3L4M5N6O7', 'Prakhar Singh', 'prakhar@geu.ac.in', 'FACULTY', TRUE),
(3, 'jyotsna', '$2a$10$aP9Z.mK8L7N6O5M4J3I2H1G0F9E8D7C6B5A4Z3Y2X1W0V9U8T7S6', 'Jyotsna Chamoli', 'jyotsna@geu.ac.in', 'FACULTY', TRUE),
(4, 'student01', '$2a$10$9M8L7K6J5I4H3G2F1E0D9C8B7A6Z5Y4X3W2V1U0T9S8R7Q6P5O4', 'Rahul Sharma', 'student01@geu.ac.in', 'STUDENT', TRUE);

INSERT INTO classrooms VALUES
(1, 'A-101', 'Main Lecture Hall', 'CLASSROOM', 80, 0, 'AVAILABLE', 'Block A', 1, 'Large lecture hall', TRUE, TRUE, FALSE),
(2, 'A-102', 'Tutorial Room 1', 'CLASSROOM', 30, 0, 'AVAILABLE', 'Block A', 1, 'Small classroom', TRUE, TRUE, FALSE),
(3, 'B-101', 'Computer Lab 1', 'LABORATORY', 40, 0, 'AVAILABLE', 'Block B', 1, 'Lab with 40 systems', FALSE, TRUE, TRUE),
(4, 'B-102', 'Computer Lab 2', 'LABORATORY', 40, 0, 'AVAILABLE', 'Block B', 1, 'Lab with 40 systems', FALSE, TRUE, TRUE),
(5, 'B-202', 'Physics Lab', 'LABORATORY', 25, 0, 'UNDER_MAINTENANCE', 'Block B', 2, 'Equipment under repair', FALSE, TRUE, FALSE),
(6, 'C-101', 'Seminar Hall', 'SEMINAR_HALL', 100, 0, 'AVAILABLE', 'Block C', 1, 'Conference venue', TRUE, TRUE, FALSE),
(7, 'A-202', 'Tutorial Room 2', 'CLASSROOM', 30, 0, 'OCCUPIED', 'Block A', 2, 'Active class', TRUE, TRUE, FALSE),
(8, 'A-301', 'Research Lab', 'LABORATORY', 20, 0, 'AVAILABLE', 'Block A', 3, 'Research facility', FALSE, FALSE, FALSE),
(9, 'C-102', 'Meeting Room', 'CONFERENCE_ROOM', 15, 0, 'BOOKED', 'Block C', 1, 'Small meeting room', TRUE, TRUE, FALSE),
(10, 'D-101', 'Auditorium', 'CLASSROOM', 200, 0, 'AVAILABLE', 'Block D', 1, 'Grand auditorium', TRUE, TRUE, FALSE);

INSERT INTO bookings VALUES
(1, 1, 2, 'Data Structures Lecture', '2026-04-28', '09:00:00', '10:30:00', 60, 'CONFIRMED', 'Regular class', NULL),
(2, 3, 3, 'Java Programming Lab', '2026-04-28', '11:00:00', '13:00:00', 35, 'CONFIRMED', 'Practical session', NULL),
(3, 6, 2, 'Spring Boot Workshop', '2026-04-29', '14:00:00', '16:00:00', 50, 'PENDING', 'Faculty workshop', NULL),
(4, 4, 3, 'Research Demo', '2026-05-01', '10:00:00', '12:00:00', 30, 'PENDING', 'Research presentation', NULL),
(5, 10, 2, 'Annual Conference', '2026-05-05', '09:00:00', '17:00:00', 150, 'CONFIRMED', 'Campus-wide event', NULL);

INSERT INTO events VALUES
(1, 'TechFest 2026 Opening', 'Annual tech festival opening ceremony', 10, 2, '2026-05-10', '09:00:00', '11:00:00', 200, 'CULTURAL', 'UPCOMING'),
(2, 'Spring Boot Workshop', 'Learn Spring Boot framework', 3, 2, '2026-04-29', '14:00:00', '16:00:00', 50, 'WORKSHOP', 'UPCOMING'),
(3, 'Mid-Semester Exam Java', 'Exam for Java (TCS 408)', 6, 1, '2026-05-03', '09:00:00', '11:00:00', 80, 'EXAM', 'UPCOMING'),
(4, 'Digital Twins Seminar', 'IoT and Digital Twins seminar', 1, 3, '2026-04-27', '15:00:00', '17:00:00', 40, 'SEMINAR', 'UPCOMING');
