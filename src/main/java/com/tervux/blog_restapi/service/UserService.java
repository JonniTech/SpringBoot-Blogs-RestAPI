package com.tervux.blog_restapi.service;

import com.tervux.blog_restapi.dto.UpdateRoleRequest;
import com.tervux.blog_restapi.dto.UserResponseDto;
import com.tervux.blog_restapi.entity.User;

import java.util.List;

public interface UserService {

    List<UserResponseDto> getAllUsers();

    UserResponseDto updateUserRole(Long userId, UpdateRoleRequest request);

    UserResponseDto getCurrentUser(User currentUser);
}
