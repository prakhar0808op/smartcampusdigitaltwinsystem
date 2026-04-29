package com.smartcampus.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "classrooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 20)
    private String roomNumber;
    @Column(nullable = false, length = 100)
    private String roomName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomType roomType;
    @Column(nullable = false)
    private int capacity;
    @Column(nullable = false)
    private int currentOccupancy = 0;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomStatus status;
    @Column(length = 50)
    private String building;
    @Column
    private int floor;
    @Column(length = 300)
    private String description;
    @Column
    private Boolean hasProjector = false;
    @Column
    private Boolean hasAC = false;
    @Column
    private Boolean hasComputers = false;
    public enum RoomType { CLASSROOM, LABORATORY, SEMINAR_HALL, CONFERENCE_ROOM }
    public enum RoomStatus { AVAILABLE, OCCUPIED, BOOKED, UNDER_MAINTENANCE }
}
