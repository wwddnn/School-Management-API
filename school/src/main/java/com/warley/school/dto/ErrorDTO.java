package com.warley.school.dto;

import java.time.Instant;

//classe que exibe dados sobre o erro para o tratamento
public class ErrorDTO {

    private Instant timestamp;
    private Integer status;
    private String error;
    private String path;

    public ErrorDTO() {
    }

    public ErrorDTO(Instant timestamp, Integer status, String error, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getPath() {
        return path;
    }

}
