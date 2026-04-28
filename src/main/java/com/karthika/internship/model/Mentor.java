package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "mentors")
public class Mentor {
    @Id private String mentorId;
    @NotBlank(message = "Name required")  private String name;
    @Email @NotBlank(message = "Email required") private String email;
    private String designation;
    private String company;
    private int maxStudents = 5;
    private int currentStudents = 0;

    public Mentor() {}
    public boolean canAcceptStudent() { return currentStudents < maxStudents; }

    public String getMentorId()            { return mentorId; }
    public void setMentorId(String v)      { this.mentorId = v; }
    public String getName()                { return name; }
    public void setName(String v)          { this.name = v; }
    public String getEmail()               { return email; }
    public void setEmail(String v)         { this.email = v; }
    public String getDesignation()         { return designation; }
    public void setDesignation(String v)   { this.designation = v; }
    public String getCompany()             { return company; }
    public void setCompany(String v)       { this.company = v; }
    public int getMaxStudents()            { return maxStudents; }
    public void setMaxStudents(int v)      { this.maxStudents = v; }
    public int getCurrentStudents()        { return currentStudents; }
    public void setCurrentStudents(int v)  { this.currentStudents = v; }
}
