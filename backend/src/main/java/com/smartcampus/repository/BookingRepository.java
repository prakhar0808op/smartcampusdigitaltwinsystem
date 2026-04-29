package com.smartcampus.repository;
import com.smartcampus.model.Booking;
import com.smartcampus.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByBookedById(Long userId);
    List<Booking> findByClassroomId(Long classroomId);
    List<Booking> findByStatus(Booking.BookingStatus status);

    @Query("SELECT b FROM Booking b WHERE b.classroom = :classroom AND b.bookingDate = :date AND b.status != 'CANCELLED' AND b.startTime < :endTime AND b.endTime > :startTime")
    List<Booking> findConflictingBookings(@Param("classroom") Classroom classroom, @Param("date") LocalDate date, @Param("startTime") LocalTime startTime, @Param("endTime") LocalTime endTime);

    long countByStatus(Booking.BookingStatus status);
}
