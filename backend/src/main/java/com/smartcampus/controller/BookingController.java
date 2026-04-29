package com.smartcampus.controller;
import com.smartcampus.model.Booking;
import com.smartcampus.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @GetMapping
    public ResponseEntity<?> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.getBookingsByUser(userId));
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        if (bookingService.hasConflict(booking.getClassroom(), booking.getBookingDate(), booking.getStartTime(), booking.getEndTime())) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Time slot conflict"));
        }
        booking.setStatus(Booking.BookingStatus.PENDING);
        return ResponseEntity.ok(bookingService.createBooking(booking));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<?> approveBooking(@PathVariable Long id, @RequestBody Map<String, String> req) {
        return ResponseEntity.ok(bookingService.approveBooking(id, req.get("remarks")));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<?> rejectBooking(@PathVariable Long id, @RequestBody Map<String, String> req) {
        return ResponseEntity.ok(bookingService.rejectBooking(id, req.get("reason")));
    }
}
