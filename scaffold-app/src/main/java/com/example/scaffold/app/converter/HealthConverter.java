package com.example.scaffold.app.converter;

import org.mapstruct.Mapper;

import com.example.scaffold.api.dto.HealthDTO;
import com.example.scaffold.api.response.HealthResponse;

@Mapper(componentModel = "spring")
public interface HealthConverter {

    HealthResponse toResponse(HealthDTO healthDTO);

}
