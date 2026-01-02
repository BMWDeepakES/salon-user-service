package com.user.service;

import com.user.dto.UserRequest;
import com.user.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getUser(Long id);

    UserResponse registerUser(UserRequest user);

    UserResponse updateUser(Long id, UserRequest user);

    String deleteUser(Long id);

    List<UserResponse> getAllUsers();

}
