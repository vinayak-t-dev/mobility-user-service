package com.mobility.userservice.service;

import com.mobility.userservice.dto.CreateUserRequest;
import com.mobility.userservice.dto.UserResponse;
import java.util.List;

public interface UserService {
    UserResponse createUser(CreateUserRequest userRequestDTO);
    List<UserResponse> getAllUsers();
}
