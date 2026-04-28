package com.karthika.internship.controller;
import com.karthika.internship.service.InternshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired private InternshipService svc;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model m) {
        String username = auth.getName();
        m.addAttribute("username",    username);
        m.addAttribute("internships", svc.getAllInternships());
        m.addAttribute("students",    svc.getAllStudents());
        m.addAttribute("mentors",     svc.getAllMentors());
        m.addAttribute("companies",   svc.getAllCompanies());
        return "user/dashboard";
    }

    @GetMapping("/internships")
    public String internships(Model m) {
        m.addAttribute("internships", svc.getAllInternships());
        m.addAttribute("students",    svc.getAllStudents());
        m.addAttribute("mentors",     svc.getAllMentors());
        m.addAttribute("companies",   svc.getAllCompanies());
        return "user/internships";
    }

    @GetMapping("/attendance")
    public String attendance(Model m) {
        m.addAttribute("records",  svc.getAllAttendance());
        m.addAttribute("students", svc.getAllStudents());
        return "user/attendance";
    }

    @GetMapping("/certificates")
    public String certificates(Model m) {
        m.addAttribute("certificates", svc.getAllCertificates());
        return "user/certificates";
    }

    @GetMapping("/evaluations")
    public String evaluations(Model m) {
        m.addAttribute("evaluations", svc.getAllEvaluations());
        m.addAttribute("students",    svc.getAllStudents());
        m.addAttribute("mentors",     svc.getAllMentors());
        return "user/evaluations";
    }

    @GetMapping("/reports")
    public String reports(Model m) {
        m.addAttribute("reports",  svc.getAllReports());
        m.addAttribute("students", svc.getAllStudents());
        return "user/reports";
    }
}
