package com.sabari.backendjourney.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PartnerRequestDTO {
    @NotBlank(message = "Partner name is required")
    @Size(min = 3, max = 30, message = "Partner name must contain 3 to 30 characters")
    private String name;

    @NotBlank(message = "Partner email is required")
    @Email(message = "The Partner email format is wrong")
    private String email;

    @NotBlank(message = "Partner staus is required")
    private String status;

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
