package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "performance_evaluations")
public class PerformanceEvaluation {
    @Id private String evaluationId;
    @NotBlank(message = "Student ID required") private String studentId;
    @NotBlank(message = "Mentor ID required")  private String mentorId;
    @DecimalMin("0.0") @DecimalMax("10.0")     private double score = 8.0;

    public PerformanceEvaluation() {}
    public String getGrade() {
        if (score >= 9) return "A+";
        if (score >= 8) return "A";
        if (score >= 7) return "B";
        if (score >= 6) return "C";
        return "D";
    }
    public String getEvaluationId()          { return evaluationId; }
    public void setEvaluationId(String v)    { this.evaluationId = v; }
    public String getStudentId()             { return studentId; }
    public void setStudentId(String v)       { this.studentId = v; }
    public String getMentorId()              { return mentorId; }
    public void setMentorId(String v)        { this.mentorId = v; }
    public double getScore()                 { return score; }
    public void setScore(double v)           { this.score = v; }
}
