package com.karthika.internship.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String notFound(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorTitle",   "Not Found");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/error";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String illegalArg(IllegalArgumentException ex, Model model) {
        model.addAttribute("errorTitle",   "Invalid Input");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/error";
    }

    @ExceptionHandler(Exception.class)
    public String general(Exception ex, Model model) {
        model.addAttribute("errorTitle",   "Unexpected Error");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/error";
    }
}
