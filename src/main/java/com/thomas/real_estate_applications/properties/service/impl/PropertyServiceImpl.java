package com.thomas.real_estate_applications.properties.service.impl;

import com.thomas.real_estate_applications.common.ResourceNotFoundException;
import com.thomas.real_estate_applications.properties.dtos.PropertyRequestDto;
import com.thomas.real_estate_applications.properties.dtos.PropertyResponseDto;
import com.thomas.real_estate_applications.properties.mapper.PropertyMapper;
import com.thomas.real_estate_applications.properties.model.PropertyModel;
import com.thomas.real_estate_applications.properties.repository.PropertyRepository;
import com.thomas.real_estate_applications.properties.service.PropertyService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PropertyServiceImpl implements PropertyService { // ideally implements PropertyService
    private final PropertyRepository propertyRepository;
    private final PropertyMapper mapper;


    // Create property
    public PropertyResponseDto createProperty(PropertyRequestDto requestDto) {
        PropertyModel property = new PropertyModel();
        property.setTitle(requestDto.getTitle());
        property.setDescription(requestDto.getDescription());
        property.setPropertyType(requestDto.getPropertyType());
        property.setStatus(requestDto.getStatus() != null ? requestDto.getStatus() : "Available");
        property.setAddress(requestDto.getAddress());
        property.setCity(requestDto.getCity());
        property.setState(requestDto.getState());
        property.setPrice(requestDto.getPrice());
        property.setYearBuilt(requestDto.getYearBuilt());
        property.setGarage(requestDto.getGarage() != null ? requestDto.getGarage() : false);
        property.setPool(requestDto.getPool() != null ? requestDto.getPool() : false);
        property.setFurnished(requestDto.getFurnished() != null ? requestDto.getFurnished() : false);
        property.setCreatedAt(requestDto.getCreatedAt() != null ? requestDto.getCreatedAt() : LocalDateTime.now());
        property.setUpdatedAt(LocalDateTime.now());

        PropertyModel saved = propertyRepository.save(property);
        return mapper.toResponse(saved);
    }
        private PropertyResponseDto mapToResponseDto(PropertyModel propertyModel) {
            PropertyResponseDto dto = new PropertyResponseDto();
            dto.setId(propertyModel.getId());
            dto.setTitle(propertyModel.getTitle());
            dto.setPropertyType(propertyModel.getPropertyType());
            dto.setPrice(propertyModel.getPrice());
            return dto;
        }
    public PropertyResponseDto getPropertyById(Long id) {
        PropertyModel property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        return mapper.toResponse(property);
    }

    // Get all properties
    public List<PropertyResponseDto> getAllProperties() {
        return propertyRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // Update property
    public PropertyResponseDto updateProperty(Long id, PropertyRequestDto requestDto) {
        PropertyModel property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));

        property.setTitle(requestDto.getTitle());
        property.setDescription(requestDto.getDescription());
        property.setPropertyType(requestDto.getPropertyType());
        property.setStatus(requestDto.getStatus() != null ? requestDto.getStatus() : property.getStatus());
        property.setAddress(requestDto.getAddress());
        property.setCity(requestDto.getCity());
        property.setState(requestDto.getState());
        property.setPrice(requestDto.getPrice());
        property.setYearBuilt(requestDto.getYearBuilt());
        property.setGarage(requestDto.getGarage() != null ? requestDto.getGarage() : property.getGarage());
        property.setPool(requestDto.getPool() != null ? requestDto.getPool() : property.getPool());
        property.setFurnished(requestDto.getFurnished() != null ? requestDto.getFurnished() : property.getFurnished());
        property.setUpdatedAt(LocalDateTime.now());

        PropertyModel updated = propertyRepository.save(property);
        return mapper.toResponse(updated);
    }

    // Delete property
    public void deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property with id not found: " + id);
        }
        propertyRepository.deleteById(id);
    }
}
