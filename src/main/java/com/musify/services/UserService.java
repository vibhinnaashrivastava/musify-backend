package com.musify.services;

import com.musify.dto.AdminRegisterRequest;
import com.musify.dto.RegisterRequest;
import com.musify.dto.UserResponse;
import com.musify.model.User;

public interface UserService {

    UserResponse addUser(RegisterRequest registerRequest);
    UserResponse addAdminUser(AdminRegisterRequest request);
    User findByEmail(String userEmail);
}
