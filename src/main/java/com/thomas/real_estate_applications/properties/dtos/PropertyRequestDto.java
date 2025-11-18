package com.thomas.real_estate_applications.properties.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PropertyRequestDto {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Property type is required")
    private String propertyType;

    @NotNull(message = "Price is required")
    private Integer price;

    private String status = "Available"; // default value

    private String address;
    private String city;
    private String state;

    private Integer yearBuilt;
    private Boolean garage;
    private Boolean pool ;
    private Boolean furnished ;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer bedrooms;
    private Integer bathrooms;
    private Integer sqft;
    private Double rating;
    private List<String> images; // URLs returned from Cloudinary

}
