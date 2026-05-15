package com.example.scaffold.app.converter;

import com.example.scaffold.api.dto.HealthDTO;
import com.example.scaffold.api.response.HealthResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HealthConverterTest {

    private final HealthConverter healthConverter = new HealthConverterImpl();

    @Test
    void shouldConvertHealthDtoToResponse() {
        HealthDTO healthDTO = HealthDTO.builder()
                .status("ok")
                .applicationName("springboot8-scaffold")
                .build();

        HealthResponse response = healthConverter.toResponse(healthDTO);

        assertThat(response.getStatus()).isEqualTo("ok");
        assertThat(response.getApplicationName()).isEqualTo("springboot8-scaffold");
    }
}
