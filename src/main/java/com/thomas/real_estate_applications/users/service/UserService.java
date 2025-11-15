package com.thomas.real_estate_applications.users.service;

import com.thomas.real_estate_applications.users.dtos.UserRequestDto;
import com.thomas.real_estate_applications.users.dtos.UserResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto requestDto);
    UserResponseDto getUserById(Long id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto updateUser(Long id, @Valid UserRequestDto request);
    void deleteUser(Long id);

}
