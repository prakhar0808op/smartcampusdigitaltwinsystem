package com.smartcampus.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String eventName;
    @Column(length = 500)
    private String description;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "classroom_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Classroom venue;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "organizer_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "password"})
    private User organizer;
    @Column(nullable = false)
    private LocalDate eventDate;
    @Column(nullable = false)
    private LocalTime startTime;
    @Column(nullable = false)
    private LocalTime endTime;
    @Column(nullable = false)
    private int expectedParticipants;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType eventType;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventStatus eventStatus;
    public enum EventType { LECTURE, SEMINAR, WORKSHOP, EXAM, CULTURAL, SPORTS, OTHER }
    public enum EventStatus { UPCOMING, ONGOING, COMPLETED, CANCELLED }
}
