package com.warley.school.dto;

public class HealthDTO {

    private final String status = "UP";
    private final String message = "School Management API is running";

    public HealthDTO() {
    }

    //somente metodo get() para ser imutavel esse DTO. nao criar metodo set()
    public String getStatus() {
        return status;
    }
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "HeathDTO{" +
                "status='" + status + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
