package com.sabari.backendjourney.dto;

import java.util.HashMap;
import java.util.Map;

public class ErrorResponseDTO {
    private int status;
    private String message;
    private Map<String, String> errors;

    public ErrorResponseDTO(int status, String message, Map<String, String> errors) {
        this.status = status;
        this.errors = errors;
        this.message = message;
    }

    public ErrorResponseDTO(int status, String message) {
        this.status = status;
        this.message = message;
        this.errors = new HashMap<>();
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
