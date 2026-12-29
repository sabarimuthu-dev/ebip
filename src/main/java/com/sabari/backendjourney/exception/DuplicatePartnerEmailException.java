package com.sabari.backendjourney.exception;

public class DuplicatePartnerEmailException extends RuntimeException {
    public DuplicatePartnerEmailException(String message) {
        super(message);
    }
}
