package com.sabari.backendjourney.exception;

import com.sabari.backendjourney.dto.ErrorResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> methodArgumentNotValidException(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult()
                .getFieldErrors()
                .forEach(
                        fieldError -> {
                            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
                        });
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(400, "Validation Failed", errors);
        return ResponseEntity.status(400).body(errorResponseDTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> exception(Exception ex) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(500, "Unexpected Error Occurred");
        return ResponseEntity.status(500).body(errorResponseDTO);
    }

    @ExceptionHandler(PartnerNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> partnerNotFoundException(PartnerNotFoundException ex) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(404, ex.getMessage());
        return ResponseEntity.status(404).body(errorResponseDTO);
    }

    @ExceptionHandler(DuplicatePartnerEmailException.class)
    public ResponseEntity<ErrorResponseDTO> duplicateEmail(DuplicatePartnerEmailException ex) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(409, ex.getMessage());
        return ResponseEntity.status(409).body(errorResponseDTO);
    }
}
