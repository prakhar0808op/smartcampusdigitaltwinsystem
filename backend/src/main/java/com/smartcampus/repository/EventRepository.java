package com.smartcampus.repository;
import com.smartcampus.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByEventStatus(Event.EventStatus status);
    List<Event> findByOrganizerId(Long organizerId);
    List<Event> findByEventType(Event.EventType type);
    List<Event> findByEventDateGreaterThanEqualOrderByEventDateAsc(LocalDate date);
}
