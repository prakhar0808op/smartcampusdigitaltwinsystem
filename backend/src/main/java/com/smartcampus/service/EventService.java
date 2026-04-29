package com.smartcampus.service;
import com.smartcampus.model.Event;
import com.smartcampus.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository.findByEventDateGreaterThanEqualOrderByEventDateAsc(LocalDate.now());
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event updateEvent(Long id, Event details) {
        return eventRepository.findById(id).map(e -> {
            e.setEventName(details.getEventName());
            e.setEventStatus(details.getEventStatus());
            return eventRepository.save(e);
        }).orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public void cancelEvent(Long id) {
        eventRepository.findById(id).ifPresent(e -> {
            e.setEventStatus(Event.EventStatus.CANCELLED);
            eventRepository.save(e);
        });
    }
}
