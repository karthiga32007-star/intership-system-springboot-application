package com.karthika.internship.repository;
import com.karthika.internship.model.AttendanceTracker;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AttendanceRepository extends JpaRepository<AttendanceTracker, Long> {
    List<AttendanceTracker> findByStudentId(String studentId);
}
