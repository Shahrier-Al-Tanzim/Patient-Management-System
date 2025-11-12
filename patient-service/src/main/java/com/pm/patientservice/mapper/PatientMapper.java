package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

import java.sql.Date;
import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO patientDT0 = new PatientResponseDTO();
        patientDT0.setId(patient.getId().toString());
        patientDT0.setName(patient.getName());
        patientDT0.setEmail(patient.getEmail());
        patientDT0.setAddress(patient.getAddress());
        patientDT0.setDateOfBirth(patient.getDateOfBirth().toString());

        return patientDT0;
    }

    public static Patient toModel(PatientRequestDTO patientRequestDTO) {
        Patient patient = new Patient();
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(Date.valueOf(patientRequestDTO.getDateOfBirth()).toLocalDate());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));

        return patient;
    }
}
