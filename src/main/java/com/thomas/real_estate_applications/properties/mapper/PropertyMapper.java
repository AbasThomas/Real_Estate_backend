package com.thomas.real_estate_applications.properties.mapper;

import com.thomas.real_estate_applications.properties.dtos.PropertyRequestDto;
import com.thomas.real_estate_applications.properties.dtos.PropertyResponseDto;
import com.thomas.real_estate_applications.properties.model.PropertyModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PropertyMapper {

    // Map ALL fields from request DTO -> entity
    @Mapping(target = "images", source = "images")
    PropertyModel toEntity(PropertyRequestDto dto);

    // Map ALL fields from entity -> response DTO
    @Mapping(target = "images", source = "images")
    PropertyResponseDto toResponse(PropertyModel model);
}
