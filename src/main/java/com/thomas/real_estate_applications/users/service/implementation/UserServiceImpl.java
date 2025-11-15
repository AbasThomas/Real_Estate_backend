package com.thomas.real_estate_applications.users.service.implementation;

import com.thomas.real_estate_applications.common.ResourceNotFoundException;
import com.thomas.real_estate_applications.users.dtos.UserRequestDto;
import com.thomas.real_estate_applications.users.dtos.UserResponseDto;
import com.thomas.real_estate_applications.users.mapper.UserMapper;
import com.thomas.real_estate_applications.users.model.User;
import com.thomas.real_estate_applications.users.repositories.UserRepository;
import com.thomas.real_estate_applications.users.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.ResourceClosedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper mapper;


    @Override
    public UserResponseDto createUser(UserRequestDto request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User saved = userRepository.save(user);

        return mapToResponseDto(saved);
    }

    private UserResponseDto mapToResponseDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPhoneNumber(user.getPhoneNumber());
        return dto;
    }

    @Override
    public UserResponseDto getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("user not found with id " + id));
        return mapper.toResponse(user);

    }
    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto){
        User user = userRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("user not found with id : " + id));
        user.setUsername(userRequestDto.getUsername());
        user.setEmail(userRequestDto.getEmail());
        user.setPhoneNumber(user.getPhoneNumber());
        user.setFullName(userRequestDto.getFullName());
        user.setUpdatedAt(LocalDateTime.now());

        User updated = userRepository.save(user);
        return mapper.toResponse(updated);

    }

    @Override
    public void deleteUser(Long id){
        if (!userRepository.existsById(id)){
            throw new ResourceNotFoundException("User with id not found: "+id);

        }
        userRepository.deleteById(id);
    }

}
