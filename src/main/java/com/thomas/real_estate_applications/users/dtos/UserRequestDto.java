package com.thomas.real_estate_applications.users.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRequestDto {
        @NotBlank(message = "username is required")
        private String username;
        @Email(message = "email must be valid")
        private String email;
        @NotBlank(message = "Phone number Required")
        private String phoneNumber;
        @NotBlank(message = "full name is required")
        private String fullName;

}
