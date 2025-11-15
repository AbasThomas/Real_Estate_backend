package com.thomas.real_estate_applications.properties.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyResponseDto {
    private Long id;
    private String title;
    private String propertyType;
    private Integer price;
}
