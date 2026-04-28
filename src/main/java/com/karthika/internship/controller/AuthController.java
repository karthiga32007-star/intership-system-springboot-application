package com.karthika.internship.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class AuthController {
    @GetMapping("/")
    public String root() { return "redirect:/login"; }

    @GetMapping("/login")
    public String login(@RequestParam(required=false) String error,
                        @RequestParam(required=false) String logout, Model m) {
        if (error  != null) m.addAttribute("error",  "Invalid username or password.");
        if (logout != null) m.addAttribute("logout", "You have been logged out.");
        return "auth/login";
    }

    @GetMapping("/error/403")
    public String denied(Model m) {
        m.addAttribute("errorTitle",   "Access Denied");
        m.addAttribute("errorMessage", "You do not have permission to view this page.");
        return "error/error";
    }
}
