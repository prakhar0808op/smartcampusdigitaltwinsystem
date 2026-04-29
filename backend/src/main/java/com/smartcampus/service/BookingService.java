package com.smartcampus.service;
import com.smartcampus.model.Booking;
import com.smartcampus.model.Classroom;
import com.smartcampus.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByBookedById(userId);
    }

    public List<Booking> getBookingsByRoom(Long roomId) {
        return bookingRepository.findByClassroomId(roomId);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Phase 3: Conflict detection
    public boolean hasConflict(Classroom classroom, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Booking> conflicts = bookingRepository.findConflictingBookings(classroom, date, startTime, endTime);
        return !conflicts.isEmpty();
    }

    public Booking approveBooking(Long id, String adminRemarks) {
        return bookingRepository.findById(id).map(b -> {
            b.setStatus(Booking.BookingStatus.CONFIRMED);
            b.setAdminRemarks(adminRemarks);
            return bookingRepository.save(b);
        }).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking rejectBooking(Long id, String reason) {
        return bookingRepository.findById(id).map(b -> {
            b.setStatus(Booking.BookingStatus.CANCELLED);
            b.setAdminRemarks("Rejected: " + reason);
            return bookingRepository.save(b);
        }).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public long getPendingCount() {
        return bookingRepository.countByStatus(Booking.BookingStatus.PENDING);
    }

    public long getConfirmedCount() {
        return bookingRepository.countByStatus(Booking.BookingStatus.CONFIRMED);
    }
}
