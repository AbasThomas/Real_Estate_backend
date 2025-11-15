package com.thomas.real_estate_applications.users.mapper;

import com.thomas.real_estate_applications.users.dtos.UserRequestDto;
import com.thomas.real_estate_applications.users.dtos.UserResponseDto;
import com.thomas.real_estate_applications.users.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDto dto);
    UserResponseDto toResponse(User user);
}
