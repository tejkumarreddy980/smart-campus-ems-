package com.smartcampus.ems.controller;

import com.smartcampus.ems.model.Event;
import com.smartcampus.ems.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventRestController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.getEventById(id).orElseThrow(() -> new RuntimeException("Event not found"));
    }

    @GetMapping("/search")
    public List<Event> search(@RequestParam String keyword) {
        return eventService.searchEvents(keyword);
    }
}
