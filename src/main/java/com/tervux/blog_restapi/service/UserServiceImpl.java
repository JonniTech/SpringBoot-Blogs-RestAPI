package com.tervux.blog_restapi.service;

import com.tervux.blog_restapi.dto.UpdateRoleRequest;
import com.tervux.blog_restapi.dto.UserResponseDto;
import com.tervux.blog_restapi.entity.User;
import com.tervux.blog_restapi.exception.ResourceNotFoundException;
import com.tervux.blog_restapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto updateUserRole(Long userId, UpdateRoleRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        user.setRole(request.getRole());

        return mapToResponseDto(userRepository.save(user));
    }

    @Override
    public UserResponseDto getCurrentUser(User currentUser) {
        if (currentUser == null) {
            throw new ResourceNotFoundException("Authenticated user not found");
        }

        User user = currentUser.getId() != null
                ? userRepository.findById(currentUser.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + currentUser.getId()))
                : userRepository.findByEmail(currentUser.getEmail())
                        .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + currentUser.getEmail()));

        return mapToResponseDto(user);
    }

    private UserResponseDto mapToResponseDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
