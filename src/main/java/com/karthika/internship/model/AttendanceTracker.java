package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "attendance")
public class AttendanceTracker {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Student ID required") private String studentId;
    @Min(0)  private int presentDays;
    @Min(1)  private int totalDays;

    public AttendanceTracker() {}
    public int getAttendancePercent() {
        if (totalDays == 0) return 0;
        return (presentDays * 100) / totalDays;
    }
    public Long getId()               { return id; }
    public String getStudentId()      { return studentId; }
    public void setStudentId(String v){ this.studentId = v; }
    public int getPresentDays()       { return presentDays; }
    public void setPresentDays(int v) { this.presentDays = v; }
    public int getTotalDays()         { return totalDays; }
    public void setTotalDays(int v)   { this.totalDays = v; }
}
