package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "students")
public class Student {
    @Id private String studentId;
    @NotBlank(message = "First name required") private String firstName;
    @NotBlank(message = "Last name required")  private String lastName;
    @Email(message = "Invalid email")          private String email;
    private String phone;
    private LocalDate birthDate;
    private String department;
    @Min(1) @Max(8) private int semester;
    @DecimalMin("0.0") @DecimalMax("10.0") private double cgpa;

    public Student() {}
    public int calculateAge() {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    public boolean isEligibleForInternship() { return cgpa >= 6.5 && calculateAge() >= 18; }
    public String getFullName() { return firstName + " " + lastName; }

    public String getStudentId()          { return studentId; }
    public void setStudentId(String v)    { this.studentId = v; }
    public String getFirstName()          { return firstName; }
    public void setFirstName(String v)    { this.firstName = v; }
    public String getLastName()           { return lastName; }
    public void setLastName(String v)     { this.lastName = v; }
    public String getEmail()              { return email; }
    public void setEmail(String v)        { this.email = v; }
    public String getPhone()              { return phone; }
    public void setPhone(String v)        { this.phone = v; }
    public LocalDate getBirthDate()       { return birthDate; }
    public void setBirthDate(LocalDate v) { this.birthDate = v; }
    public String getDepartment()         { return department; }
    public void setDepartment(String v)   { this.department = v; }
    public int getSemester()              { return semester; }
    public void setSemester(int v)        { this.semester = v; }
    public double getCgpa()               { return cgpa; }
    public void setCgpa(double v)         { this.cgpa = v; }
}
