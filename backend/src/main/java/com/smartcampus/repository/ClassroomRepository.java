package com.smartcampus.repository;
import com.smartcampus.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    List<Classroom> findByStatus(Classroom.RoomStatus status);
    List<Classroom> findByRoomType(Classroom.RoomType roomType);
    List<Classroom> findByBuilding(String building);
    Optional<Classroom> findByRoomNumber(String roomNumber);
}
