package com.pm.patientservice.dto;

import com.pm.patientservice.dto.validators.CreatePatientValidationGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank(message = "Name is mandatory")
    @Size(max = 100, message = "Name Cannot Exceed 100 characters")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Size(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Address is mandatory")
    private String address;


    @NotBlank(message = "Date of Birth is mandatory")
    private String dateOfBirth;


    @NotBlank(groups = CreatePatientValidationGroup.class, message = "Registered date is required")
    private String registeredDate;

    public @NotBlank(message = "Name is mandatory") @Size(max = 100, message = "Name Cannot Exceed 100 characters") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Name is mandatory") @Size(max = 100, message = "Name Cannot Exceed 100 characters") String name) {
        this.name = name;
    }

    public @NotBlank(message = "Email is mandatory") @Size(message = "Email should be valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is mandatory") @Size(message = "Email should be valid") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Address is mandatory") String getAddress() {
        return address;
    }

    public void setAddress(@NotBlank(message = "Address is mandatory") String address) {
        this.address = address;
    }

    public @NotBlank(message = "Date of Birth is mandatory") String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@NotBlank(message = "Date of Birth is mandatory") String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(@NotBlank(message = "Registered date is required") String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
