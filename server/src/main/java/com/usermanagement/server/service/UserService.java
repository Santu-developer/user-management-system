package com.usermanagement.server.service;

import com.usermanagement.server.dto.request.SignupRequest;
import com.usermanagement.server.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(SignupRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, SignupRequest request);

    void deleteUser(Long id);
}
