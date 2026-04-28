package com.karthika.internship.service;

import com.karthika.internship.exception.ResourceNotFoundException;
import com.karthika.internship.model.*;
import com.karthika.internship.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InternshipService {

    @Autowired private StudentRepository     studentRepo;
    @Autowired private MentorRepository      mentorRepo;
    @Autowired private CompanyRepository     companyRepo;
    @Autowired private InternshipRepository  internshipRepo;
    @Autowired private AttendanceRepository  attendanceRepo;
    @Autowired private CertificateRepository certificateRepo;
    @Autowired private EvaluationRepository  evaluationRepo;
    @Autowired private ProgressReportRepository progressRepo;

    // STUDENT
    public List<Student> getAllStudents()           { return studentRepo.findAll(); }
    public Student saveStudent(Student s)           { return studentRepo.save(s); }
    public Student getStudentById(String id)        { return studentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id)); }
    public void deleteStudent(String id)            { studentRepo.deleteById(id); }
    public long countStudents()                     { return studentRepo.count(); }

    // MENTOR
    public List<Mentor> getAllMentors()             { return mentorRepo.findAll(); }
    public Mentor saveMentor(Mentor m)              { return mentorRepo.save(m); }
    public Mentor getMentorById(String id)          { return mentorRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mentor not found: " + id)); }
    public void deleteMentor(String id)             { mentorRepo.deleteById(id); }
    public long countMentors()                      { return mentorRepo.count(); }

    // COMPANY
    public List<Company> getAllCompanies()          { return companyRepo.findAll(); }
    public Company saveCompany(Company c)           { return companyRepo.save(c); }
    public Company getCompanyById(String id)        { return companyRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found: " + id)); }
    public void deleteCompany(String id)            { companyRepo.deleteById(id); }
    public long countCompanies()                    { return companyRepo.count(); }

    // INTERNSHIP
    public List<Internship> getAllInternships()     { return internshipRepo.findAll(); }
    public Internship saveInternship(Internship i)  { return internshipRepo.save(i); }
    public Internship getInternshipById(String id)  { return internshipRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Internship not found: " + id)); }
    public List<Internship> getInternshipsByStudent(String sid) { return internshipRepo.findByStudentId(sid); }
    public void deleteInternship(String id)         { internshipRepo.deleteById(id); }
    public long countInternships()                  { return internshipRepo.count(); }

    // ATTENDANCE
    public List<AttendanceTracker> getAllAttendance()                       { return attendanceRepo.findAll(); }
    public AttendanceTracker saveAttendance(AttendanceTracker a)            { return attendanceRepo.save(a); }
    public List<AttendanceTracker> getAttendanceByStudent(String sid)       { return attendanceRepo.findByStudentId(sid); }

    // CERTIFICATE
    public List<Certificate> getAllCertificates()                           { return certificateRepo.findAll(); }
    public Certificate saveCertificate(Certificate c)                       { return certificateRepo.save(c); }

    // EVALUATION
    public List<PerformanceEvaluation> getAllEvaluations()                  { return evaluationRepo.findAll(); }
    public PerformanceEvaluation saveEvaluation(PerformanceEvaluation e)    { return evaluationRepo.save(e); }
    public List<PerformanceEvaluation> getEvaluationsByStudent(String sid)  { return evaluationRepo.findByStudentId(sid); }

    // PROGRESS REPORT
    public List<ProgressReport> getAllReports()                             { return progressRepo.findAll(); }
    public ProgressReport saveReport(ProgressReport r)                      { return progressRepo.save(r); }
    public List<ProgressReport> getReportsByStudent(String sid)             { return progressRepo.findByStudentId(sid); }
}
