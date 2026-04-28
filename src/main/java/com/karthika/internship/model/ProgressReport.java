package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "progress_reports")
public class ProgressReport {
    @Id private String reportId;
    @NotBlank(message = "Student ID required")  private String studentId;
    @NotBlank(message = "Week number required")  private String weekNumber;
    @Column(length = 1000) private String remarks;

    public ProgressReport() {}
    public String getReportId()         { return reportId; }
    public void setReportId(String v)   { this.reportId = v; }
    public String getStudentId()        { return studentId; }
    public void setStudentId(String v)  { this.studentId = v; }
    public String getWeekNumber()       { return weekNumber; }
    public void setWeekNumber(String v) { this.weekNumber = v; }
    public String getRemarks()          { return remarks; }
    public void setRemarks(String v)    { this.remarks = v; }
}
