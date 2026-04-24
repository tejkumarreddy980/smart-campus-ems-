package com.smartcampus.ems.controller;

import com.smartcampus.ems.model.Event;
import com.smartcampus.ems.model.Registration;
import com.smartcampus.ems.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public String home(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("events", eventService.searchEvents(keyword));
        } else {
            model.addAttribute("events", eventService.getAllEvents());
        }
        return "index";
    }

    @GetMapping("/events/{id}")
    public String viewEvent(@PathVariable Long id, Model model) {
        Event event = eventService.getEventById(id).orElseThrow(() -> new RuntimeException("Event not found"));
        model.addAttribute("event", event);
        model.addAttribute("registration", new Registration());
        return "event-details";
    }

    @PostMapping("/register/{id}")
    public String registerForEvent(@PathVariable Long id, @Valid @ModelAttribute Registration registration, BindingResult result, Model model) {
        if (result.hasErrors()) {
            Event event = eventService.getEventById(id).orElseThrow(() -> new RuntimeException("Event not found"));
            model.addAttribute("event", event);
            return "event-details";
        }
        eventService.registerStudent(id, registration);
        return "redirect:/?success=true";
    }

    @GetMapping("/my-registrations")
    public String myRegistrations(@RequestParam(required = false) String email, Model model) {
        if (email != null && !email.isEmpty()) {
            model.addAttribute("registrations", eventService.getRegistrationsByEmail(email));
        }
        return "my-registrations";
    }
}
