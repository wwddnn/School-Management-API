package com.warley.school.controllers;

import com.warley.school.dto.CustomErrorDTO;
import com.warley.school.dto.ValidationCustomErrorDTO;
import com.warley.school.services.exceptions.DuplicateCodigoException;
import com.warley.school.services.exceptions.DuplicateEmailException;
import com.warley.school.services.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice //é um manipulador global de exceções para controladores de toda a aplicação. evita duplicação de código de tratamento de exceções.
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CustomErrorDTO> handleResourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND; //Resource not found
        CustomErrorDTO dto = new CustomErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<CustomErrorDTO> handleDuplicateEmail(DuplicateEmailException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT; //409
        CustomErrorDTO dto = new CustomErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<CustomErrorDTO> handleDataIntegrityViolation(DataIntegrityViolationException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT; //409
        String message = "Operação não permitida por conflito de integridade nos dados";
        CustomErrorDTO dto = new CustomErrorDTO(Instant.now(), status.value(),message, request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomErrorDTO> handleMethodArgumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY; //422
        ValidationCustomErrorDTO dto = new ValidationCustomErrorDTO(Instant.now(), status.value(),"Dados inválidos", request.getRequestURI());

        for(FieldError fieldError : e.getBindingResult().getFieldErrors()) {
            dto.addError(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<CustomErrorDTO> handleMessageNotReadable(HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST; //400
        CustomErrorDTO dto = new CustomErrorDTO(Instant.now(), status.value(),
                "Corpo da requisição inválido ou mal formulado", request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

    @ExceptionHandler(DuplicateCodigoException.class)
    public ResponseEntity<CustomErrorDTO> handleDuplicateCodigo(DuplicateCodigoException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT; //409
        CustomErrorDTO dto = new CustomErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(dto);

    }

}
