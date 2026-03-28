package com.tervux.blog_restapi.service;

import com.tervux.blog_restapi.dto.AuthResponse;
import com.tervux.blog_restapi.dto.LoginRequest;
import com.tervux.blog_restapi.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
