package com.smartcampus.ems.util;

import com.smartcampus.ems.model.Event;
import com.smartcampus.ems.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EventRepository eventRepository;

    @Override
    public void run(String... args) throws Exception {
        if (eventRepository.count() == 0) {
            // 🎭 Cultural & Fun Events
            eventRepository.save(new Event(null, "Annual Day Celebration", "The grandest event of the year celebrating our college's achievements.", LocalDateTime.now().plusDays(30), "Main Auditorium", "Admin", "Cultural", 1000, 0));
            eventRepository.save(new Event(null, "Cultural Fest", "A 3-day extravaganza of music, dance, and arts.", LocalDateTime.now().plusDays(45), "Main Ground", "Cultural Committee", "Cultural", 2000, 0));
            eventRepository.save(new Event(null, "Dance Competition", "Showcase your moves! Solo and Group categories.", LocalDateTime.now().plusDays(15), "Open Air Theatre", "Dance Club", "Cultural", 200, 0));
            eventRepository.save(new Event(null, "Singing Competition", "Voice of the Campus - semi-finals.", LocalDateTime.now().plusDays(16), "Seminar Hall 1", "Music Club", "Cultural", 150, 0));
            eventRepository.save(new Event(null, "Drama / Skit Competition", "Intra-college theatre competition.", LocalDateTime.now().plusDays(20), "Mini Hall", "Theatre Club", "Cultural", 100, 0));

            // 🎨 Creative Events
            eventRepository.save(new Event(null, "Drawing Competition", "Theme: Future of Technology.", LocalDateTime.now().plusDays(5), "Fine Arts Room", "Arts Club", "Creative", 50, 0));
            eventRepository.save(new Event(null, "Painting Competition", "Live landscape painting session.", LocalDateTime.now().plusDays(6), "College Garden", "Arts Club", "Creative", 40, 0));
            eventRepository.save(new Event(null, "Photography Contest", "Capture the campus life.", LocalDateTime.now().plusDays(12), "Online Submission", "Media Club", "Creative", 100, 0));
            eventRepository.save(new Event(null, "Essay Writing Competition", "National level essay writing contest.", LocalDateTime.now().plusDays(8), "Library Hall", "Literature Club", "Creative", 80, 0));
            eventRepository.save(new Event(null, "Poster Making Event", "Design posters for environment awareness.", LocalDateTime.now().plusDays(7), "Design Lab", "Green Cell", "Creative", 60, 0));

            // 🏆 Sports & Games
            eventRepository.save(new Event(null, "Cricket Tournament", "Inter-departmental T20 championship.", LocalDateTime.now().plusDays(10), "Sports Complex Ground", "Sports Dept", "Sports", 500, 0));
            eventRepository.save(new Event(null, "Football Match", "Friendly match against neighboring college.", LocalDateTime.now().plusDays(11), "Football Turf", "Sports Dept", "Sports", 300, 0));
            eventRepository.save(new Event(null, "Athletics / Sports Day", "Annual track and field events.", LocalDateTime.now().plusDays(60), "Main Ground", "Sports Dept", "Sports", 1500, 0));
            eventRepository.save(new Event(null, "Badminton Competition", "Singles and Doubles tournament.", LocalDateTime.now().plusDays(14), "Indoor Stadium", "Sports Dept", "Sports", 64, 0));

            // 🎉 Social & Festival Events
            eventRepository.save(new Event(null, "Freshers Party", "Welcome party for the 2026 Batch.", LocalDateTime.now().plusDays(2), "Convention Center", "Student Council", "Social", 800, 0));
            eventRepository.save(new Event(null, "Farewell Party", "Wishing our seniors the best of luck.", LocalDateTime.now().plusMonths(3), "Grand Ballroom", "Student Council", "Social", 600, 0));
            eventRepository.save(new Event(null, "Festival Celebration", "Diwali & Pongal combined campus celebration.", LocalDateTime.now().plusDays(25), "Main Quadrangle", "Social Club", "Festival", 1200, 0));
            eventRepository.save(new Event(null, "Food Festival", "Taste cuisines from every department.", LocalDateTime.now().plusDays(22), "Parking Zone A", "Management", "Social", 1000, 0));

            // 📚 General Campus Events
            eventRepository.save(new Event(null, "Seminar: Future of AI", "Guest lecture by industry lead from Google.", LocalDateTime.now().plusDays(4), "Convention Hall", "Computer Science", "General", 300, 0));
            eventRepository.save(new Event(null, "Awareness Program", "Health and Environment awareness talk.", LocalDateTime.now().plusDays(3), "Gallery Hall", "Health Club", "General", 150, 0));
        }
    }
}
