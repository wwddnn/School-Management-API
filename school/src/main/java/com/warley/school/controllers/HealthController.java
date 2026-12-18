package com.warley.school.controllers;

import com.warley.school.dto.HealthDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<HealthDTO> health() {
        HealthDTO dto = new HealthDTO();
        return ResponseEntity.ok(dto);
    }
}
