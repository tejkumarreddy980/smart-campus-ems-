package com.smartcampus.ems.service;

import com.smartcampus.ems.model.Event;
import com.smartcampus.ems.model.Registration;
import com.smartcampus.ems.repository.EventRepository;
import com.smartcampus.ems.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public List<Event> searchEvents(String keyword) {
        return eventRepository.findByDepartmentContainingIgnoreCaseOrTypeContainingIgnoreCase(keyword, keyword);
    }

    @Transactional
    public Registration registerStudent(Long eventId, Registration registration) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        
        registration.setEvent(event);
        Registration saved = registrationRepository.save(registration);
        
        event.setRegisteredCount(event.getRegisteredCount() + 1);
        eventRepository.save(event);
        
        return saved;
    }

    public List<Registration> getRegistrationsByEmail(String email) {
        return registrationRepository.findByStudentEmail(email);
    }

    public List<Object[]> getStats() {
        return eventRepository.getRegistrationStatsByType();
    }

    public List<Registration> getRegistrationsByEventId(Long eventId) {
        return registrationRepository.findByEventId(eventId);
    }
}
