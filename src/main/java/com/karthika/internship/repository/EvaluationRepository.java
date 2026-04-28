package com.karthika.internship.repository;
import com.karthika.internship.model.PerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EvaluationRepository extends JpaRepository<PerformanceEvaluation, String> {
    List<PerformanceEvaluation> findByStudentId(String studentId);
}
