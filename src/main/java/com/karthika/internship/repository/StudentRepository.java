package com.karthika.internship.repository;
import com.karthika.internship.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student, String> {}
