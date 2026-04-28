package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "internships")
public class Internship {
    @Id private String internshipId;
    @NotBlank(message = "Title required") private String title;
    private String studentId;
    private String mentorId;
    private String companyId;
    private LocalDate startDate;
    private LocalDate endDate;

    public Internship() {}
    public String getInternshipId()          { return internshipId; }
    public void setInternshipId(String v)    { this.internshipId = v; }
    public String getTitle()                 { return title; }
    public void setTitle(String v)           { this.title = v; }
    public String getStudentId()             { return studentId; }
    public void setStudentId(String v)       { this.studentId = v; }
    public String getMentorId()              { return mentorId; }
    public void setMentorId(String v)        { this.mentorId = v; }
    public String getCompanyId()             { return companyId; }
    public void setCompanyId(String v)       { this.companyId = v; }
    public LocalDate getStartDate()          { return startDate; }
    public void setStartDate(LocalDate v)    { this.startDate = v; }
    public LocalDate getEndDate()            { return endDate; }
    public void setEndDate(LocalDate v)      { this.endDate = v; }
}
