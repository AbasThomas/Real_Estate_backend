package com.thomas.real_estate_applications.properties.service;

import com.thomas.real_estate_applications.properties.dtos.PropertyRequestDto;
import com.thomas.real_estate_applications.properties.dtos.PropertyResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface PropertyService {
    PropertyResponseDto createProperty(PropertyRequestDto propertyRequestDto);
    PropertyResponseDto getPropertyById(Long id);
    List<PropertyResponseDto> getAllProperties();
    PropertyResponseDto updateProperty(Long id, @Valid PropertyRequestDto requestDto);
    void deleteProperty(Long id);
}
