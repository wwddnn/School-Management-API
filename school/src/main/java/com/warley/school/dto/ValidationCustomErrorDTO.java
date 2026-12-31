package com.warley.school.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
//representa os erros do Bean Validation
//Extende CustomErrorDTO e adiciona os erros por campo
public class ValidationCustomErrorDTO extends CustomErrorDTO {

    private final List<FieldMessageDTO> errors = new ArrayList<>();

    public ValidationCustomErrorDTO() {
    }

    public ValidationCustomErrorDTO(Instant timestamp, Integer status, String error, String path) {
        super(timestamp, status, error, path);
    }

    public List<FieldMessageDTO> getErrors() {
        return List.copyOf(errors);
    }

    public void addError(String fieldName, String message) {
        errors.add(new FieldMessageDTO(fieldName, message));
    }

}
