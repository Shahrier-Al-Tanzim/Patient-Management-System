package com.pm.patientservice.exception;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
