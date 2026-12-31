package com.warley.school.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
//representa os erros da validação
//é uma extensão da classe ErrorDTO
public class ValidationErrorDTO extends ErrorDTO {

    private List<FieldMessageDTO> errors = new ArrayList<>();

    public ValidationErrorDTO() {}

    public ValidationErrorDTO(Instant timestamp, Integer status, String error, String path) {
        super(timestamp, status, error, path);
    }

    public List<FieldMessageDTO> getErrors() {
        return errors;
    }

    public void addError(String fieldName, String message) {
        errors.add(new FieldMessageDTO(fieldName, message));
    }

}
