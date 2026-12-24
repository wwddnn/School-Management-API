package com.warley.school.dto;

import java.time.Instant;

public record ErrorDTO(Instant timestamp, Integer status, String error, String path) {
}
