package com.thomas.real_estate_applications.properties.mapper;

import com.thomas.real_estate_applications.properties.dtos.PropertyRequestDto;
import com.thomas.real_estate_applications.properties.dtos.PropertyResponseDto;
import com.thomas.real_estate_applications.properties.model.PropertyModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    PropertyModel toEntity(PropertyRequestDto dto);
    PropertyResponseDto toResponse(PropertyModel property);
}
