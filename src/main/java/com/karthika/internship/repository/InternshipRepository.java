package com.karthika.internship.repository;
import com.karthika.internship.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface InternshipRepository extends JpaRepository<Internship, String> {
    List<Internship> findByStudentId(String studentId);
}
