package com.thomas.real_estate_applications.properties.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyResponseDto {
    private Long id;
    private String title;
    private String description;
    private String propertyType;
    private Integer price;

    private String status; // default value

    private String address;
    private String city;
    private String state;

    private Integer yearBuilt;
    private Boolean garage;
    private Boolean pool ;
    private Boolean furnished ;
    private Integer bedrooms;
    private Integer bathrooms;
    private Integer sqft;
    private Double rating;
    private List<String> images; // URLs from Cloudinary

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
