package com.karthika.internship.repository;
import com.karthika.internship.model.ProgressReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProgressReportRepository extends JpaRepository<ProgressReport, String> {
    List<ProgressReport> findByStudentId(String studentId);
}
