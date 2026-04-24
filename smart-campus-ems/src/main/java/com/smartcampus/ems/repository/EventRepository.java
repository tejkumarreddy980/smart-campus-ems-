package com.smartcampus.ems.repository;

import com.smartcampus.ems.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    List<Event> findByDepartmentContainingIgnoreCaseOrTypeContainingIgnoreCase(String department, String type);
    
    @Query("SELECT e.type, COUNT(r) FROM Event e LEFT JOIN Registration r ON e.id = r.event.id GROUP BY e.type")
    List<Object[]> getRegistrationStatsByType();
}
