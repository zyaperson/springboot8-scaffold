package com.example.scaffold.app.controller;

import com.example.scaffold.api.dto.HealthDTO;
import com.example.scaffold.api.response.HealthResponse;
import com.example.scaffold.app.converter.HealthConverter;
import com.example.scaffold.common.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HealthController {

    private final HealthConverter healthConverter;

    @Value("${spring.application.name}")
    private String applicationName;

    @GetMapping("/health")
    public Result<HealthResponse> health() {
        HealthDTO healthDTO = HealthDTO.builder()
                .status("ok")
                .applicationName(applicationName)
                .build();
        return Result.success(healthConverter.toResponse(healthDTO));
    }
}
