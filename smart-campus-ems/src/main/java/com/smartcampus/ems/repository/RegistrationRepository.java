package com.smartcampus.ems.repository;

import com.smartcampus.ems.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByStudentEmail(String studentEmail);
    List<Registration> findByEventId(Long eventId);
}
