package com.karthika.internship.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "companies")
public class Company {
    @Id private String companyId;
    @NotBlank(message = "Company name required") private String name;
    private String industry;
    private String address;

    public Company() {}
    public String getCompanyId()        { return companyId; }
    public void setCompanyId(String v)  { this.companyId = v; }
    public String getName()             { return name; }
    public void setName(String v)       { this.name = v; }
    public String getIndustry()         { return industry; }
    public void setIndustry(String v)   { this.industry = v; }
    public String getAddress()          { return address; }
    public void setAddress(String v)    { this.address = v; }
}
