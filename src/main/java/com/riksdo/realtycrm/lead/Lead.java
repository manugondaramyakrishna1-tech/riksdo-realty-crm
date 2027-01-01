package com.riksdo.realtycrm.lead;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="leads")
public class Lead {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String customerName;
    @NotBlank private String phone;
    private String preferredLocation;
    private String propertyType;
    private String budget;
    private String purpose;
    private String status = "NEW";
    private LocalDate nextFollowUp;
    private String notes;
    private boolean consentToWhatsapp;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate void touch(){ updatedAt=LocalDateTime.now(); }
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getPreferredLocation(){return preferredLocation;} public void setPreferredLocation(String v){preferredLocation=v;}
    public String getPropertyType(){return propertyType;} public void setPropertyType(String v){propertyType=v;}
    public String getBudget(){return budget;} public void setBudget(String v){budget=v;}
    public String getPurpose(){return purpose;} public void setPurpose(String v){purpose=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDate getNextFollowUp(){return nextFollowUp;} public void setNextFollowUp(LocalDate v){nextFollowUp=v;}
    public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
    public boolean isConsentToWhatsapp(){return consentToWhatsapp;} public void setConsentToWhatsapp(boolean v){consentToWhatsapp=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
