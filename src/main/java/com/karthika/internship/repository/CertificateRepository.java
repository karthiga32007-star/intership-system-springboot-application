package com.karthika.internship.repository;
import com.karthika.internship.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CertificateRepository extends JpaRepository<Certificate, String> {}
