package com.karthika.internship.repository;
import com.karthika.internship.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CompanyRepository extends JpaRepository<Company, String> {}
