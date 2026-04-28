package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "certificates")
public class Certificate {
    @Id private String certificateId;
    @NotBlank(message = "Student name required")      private String studentName;
    @NotBlank(message = "Internship title required")  private String internshipTitle;
    private LocalDate issuedDate = LocalDate.now();

    public Certificate() {}
    public String getCertificateId()          { return certificateId; }
    public void setCertificateId(String v)    { this.certificateId = v; }
    public String getStudentName()            { return studentName; }
    public void setStudentName(String v)      { this.studentName = v; }
    public String getInternshipTitle()        { return internshipTitle; }
    public void setInternshipTitle(String v)  { this.internshipTitle = v; }
    public LocalDate getIssuedDate()          { return issuedDate; }
    public void setIssuedDate(LocalDate v)    { this.issuedDate = v; }
}
