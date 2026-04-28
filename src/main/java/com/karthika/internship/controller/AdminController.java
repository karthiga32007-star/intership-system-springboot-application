package com.karthika.internship.controller;
import com.karthika.internship.model.*;
import com.karthika.internship.service.InternshipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private InternshipService svc;

    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        m.addAttribute("totalStudents",     svc.countStudents());
        m.addAttribute("totalMentors",      svc.countMentors());
        m.addAttribute("totalCompanies",    svc.countCompanies());
        m.addAttribute("totalInternships",  svc.countInternships());
        m.addAttribute("students",          svc.getAllStudents());
        m.addAttribute("internships",       svc.getAllInternships());
        return "admin/dashboard";
    }

    /* ---- STUDENTS ---- */
    @GetMapping("/students")
    public String students(Model m) { m.addAttribute("students", svc.getAllStudents()); return "admin/students"; }

    @GetMapping("/students/add")
    public String addStudentForm(Model m) { m.addAttribute("student", new Student()); return "admin/student-form"; }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable String id, Model m) { m.addAttribute("student", svc.getStudentById(id)); return "admin/student-form"; }

    @PostMapping("/students/save")
    public String saveStudent(@Valid @ModelAttribute Student s, BindingResult br, RedirectAttributes ra) {
        if (br.hasErrors()) return "admin/student-form";
        svc.saveStudent(s);
        ra.addFlashAttribute("success", "Student saved successfully!");
        return "redirect:/admin/students";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable String id, RedirectAttributes ra) {
        svc.deleteStudent(id); ra.addFlashAttribute("success","Student deleted."); return "redirect:/admin/students";
    }

    /* ---- MENTORS ---- */
    @GetMapping("/mentors")
    public String mentors(Model m) { m.addAttribute("mentors", svc.getAllMentors()); return "admin/mentors"; }

    @GetMapping("/mentors/add")
    public String addMentorForm(Model m) { m.addAttribute("mentor", new Mentor()); return "admin/mentor-form"; }

    @GetMapping("/mentors/edit/{id}")
    public String editMentorForm(@PathVariable String id, Model m) { m.addAttribute("mentor", svc.getMentorById(id)); return "admin/mentor-form"; }

    @PostMapping("/mentors/save")
    public String saveMentor(@Valid @ModelAttribute Mentor mentor, BindingResult br, RedirectAttributes ra) {
        if (br.hasErrors()) return "admin/mentor-form";
        svc.saveMentor(mentor); ra.addFlashAttribute("success","Mentor saved!"); return "redirect:/admin/mentors";
    }

    @GetMapping("/mentors/delete/{id}")
    public String deleteMentor(@PathVariable String id, RedirectAttributes ra) {
        svc.deleteMentor(id); ra.addFlashAttribute("success","Mentor deleted."); return "redirect:/admin/mentors";
    }

    /* ---- COMPANIES ---- */
    @GetMapping("/companies")
    public String companies(Model m) { m.addAttribute("companies", svc.getAllCompanies()); return "admin/companies"; }

    @GetMapping("/companies/add")
    public String addCompanyForm(Model m) { m.addAttribute("company", new Company()); return "admin/company-form"; }

    @GetMapping("/companies/edit/{id}")
    public String editCompanyForm(@PathVariable String id, Model m) { m.addAttribute("company", svc.getCompanyById(id)); return "admin/company-form"; }

    @PostMapping("/companies/save")
    public String saveCompany(@Valid @ModelAttribute Company c, BindingResult br, RedirectAttributes ra) {
        if (br.hasErrors()) return "admin/company-form";
        svc.saveCompany(c); ra.addFlashAttribute("success","Company saved!"); return "redirect:/admin/companies";
    }

    @GetMapping("/companies/delete/{id}")
    public String deleteCompany(@PathVariable String id, RedirectAttributes ra) {
        svc.deleteCompany(id); ra.addFlashAttribute("success","Company deleted."); return "redirect:/admin/companies";
    }

    /* ---- INTERNSHIPS ---- */
    @GetMapping("/internships")
    public String internships(Model m) {
        m.addAttribute("internships", svc.getAllInternships());
        m.addAttribute("students",    svc.getAllStudents());
        m.addAttribute("mentors",     svc.getAllMentors());
        m.addAttribute("companies",   svc.getAllCompanies());
        return "admin/internships";
    }

    @GetMapping("/internships/add")
    public String addInternshipForm(Model m) {
        m.addAttribute("internship", new Internship());
        m.addAttribute("students",   svc.getAllStudents());
        m.addAttribute("mentors",    svc.getAllMentors());
        m.addAttribute("companies",  svc.getAllCompanies());
        return "admin/internship-form";
    }

    @PostMapping("/internships/save")
    public String saveInternship(@Valid @ModelAttribute Internship i, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            m.addAttribute("students",  svc.getAllStudents());
            m.addAttribute("mentors",   svc.getAllMentors());
            m.addAttribute("companies", svc.getAllCompanies());
            return "admin/internship-form";
        }
        if (i.getStartDate() == null) i.setStartDate(LocalDate.now());
        if (i.getEndDate()   == null) i.setEndDate(LocalDate.now().plusMonths(3));
        svc.saveInternship(i); ra.addFlashAttribute("success","Internship saved!"); return "redirect:/admin/internships";
    }

    @GetMapping("/internships/delete/{id}")
    public String deleteInternship(@PathVariable String id, RedirectAttributes ra) {
        svc.deleteInternship(id); ra.addFlashAttribute("success","Internship deleted."); return "redirect:/admin/internships";
    }

    /* ---- ATTENDANCE ---- */
    @GetMapping("/attendance")
    public String attendance(Model m) {
        m.addAttribute("records",   svc.getAllAttendance());
        m.addAttribute("students",  svc.getAllStudents());
        m.addAttribute("newRecord", new AttendanceTracker());
        return "admin/attendance";
    }

    @PostMapping("/attendance/save")
    public String saveAttendance(@Valid @ModelAttribute("newRecord") AttendanceTracker a, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            m.addAttribute("records",  svc.getAllAttendance());
            m.addAttribute("students", svc.getAllStudents());
            return "admin/attendance";
        }
        svc.saveAttendance(a); ra.addFlashAttribute("success","Attendance recorded!"); return "redirect:/admin/attendance";
    }

    /* ---- CERTIFICATES ---- */
    @GetMapping("/certificates")
    public String certificates(Model m) {
        m.addAttribute("certificates", svc.getAllCertificates());
        m.addAttribute("newCert",      new Certificate());
        return "admin/certificates";
    }

    @PostMapping("/certificates/save")
    public String saveCertificate(@Valid @ModelAttribute("newCert") Certificate c, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) { m.addAttribute("certificates", svc.getAllCertificates()); return "admin/certificates"; }
        c.setIssuedDate(LocalDate.now());
        svc.saveCertificate(c); ra.addFlashAttribute("success","Certificate issued!"); return "redirect:/admin/certificates";
    }

    /* ---- EVALUATIONS ---- */
    @GetMapping("/evaluations")
    public String evaluations(Model m) {
        m.addAttribute("evaluations", svc.getAllEvaluations());
        m.addAttribute("students",    svc.getAllStudents());
        m.addAttribute("mentors",     svc.getAllMentors());
        m.addAttribute("newEval",     new PerformanceEvaluation());
        return "admin/evaluations";
    }

    @PostMapping("/evaluations/save")
    public String saveEvaluation(@Valid @ModelAttribute("newEval") PerformanceEvaluation e, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            m.addAttribute("evaluations", svc.getAllEvaluations());
            m.addAttribute("students",    svc.getAllStudents());
            m.addAttribute("mentors",     svc.getAllMentors());
            return "admin/evaluations";
        }
        svc.saveEvaluation(e); ra.addFlashAttribute("success","Evaluation saved!"); return "redirect:/admin/evaluations";
    }

    /* ---- PROGRESS REPORTS ---- */
    @GetMapping("/reports")
    public String reports(Model m) {
        m.addAttribute("reports",  svc.getAllReports());
        m.addAttribute("students", svc.getAllStudents());
        m.addAttribute("newReport", new ProgressReport());
        return "admin/reports";
    }

    @PostMapping("/reports/save")
    public String saveReport(@Valid @ModelAttribute("newReport") ProgressReport r, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            m.addAttribute("reports",  svc.getAllReports());
            m.addAttribute("students", svc.getAllStudents());
            return "admin/reports";
        }
        svc.saveReport(r); ra.addFlashAttribute("success","Report saved!"); return "redirect:/admin/reports";
    }
}
