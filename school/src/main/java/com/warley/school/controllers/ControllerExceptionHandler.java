package com.warley.school.controllers;

import com.warley.school.dto.ErrorDTO;
import com.warley.school.services.exceptions.DuplicateEmailException;
import com.warley.school.services.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice //é um manipulador global de exceções para controladores de toda a aplicação. evita duplicação de código de tratamento de exceções.
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleResourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND; //Resource not found
        ErrorDTO dto = new ErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ErrorDTO> handleDuplicateEmail(DuplicateEmailException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        ErrorDTO dto = new ErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDTO> handleDataIntegrityViolation(DataIntegrityViolationException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        String message = "Operação não permitida por conflito de integridade nos dados";
        ErrorDTO dto = new ErrorDTO(Instant.now(), status.value(),message, request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }
}
