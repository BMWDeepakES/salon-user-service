package com.user.service.impl;

import com.user.dto.UserException;
import com.user.dto.UserRequest;
import com.user.dto.UserResponse;
import com.user.dto.mapper.UserMapper;
import com.user.modal.User;
import com.user.repository.UserRepository;
import com.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private static final String USER_NOT_FOUND = "User not found with id: ";

    @Override
    public UserResponse getUser(Long id) {
        try {
            Optional<User> user = userRepository.findById(id);
            if (user.isPresent()) {
                return userMapper.generateUserToUserResponse(user.get());
            }else {
                throw new UserException(USER_NOT_FOUND + id);
            }
        } catch (Exception e) {
            throw new UserException(USER_NOT_FOUND + id);
        }
    }

    @Override
    public UserResponse registerUser(UserRequest user) {
        try {
            User userObj = userMapper.generateUserRequestToUser(user);
            User savedUser = userRepository.save(userObj);
            return userMapper.generateUserToUserResponse(savedUser);
        } catch (Exception e) {
            throw new UserException("Failed to register user: " + e.getMessage());
        }
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest user) {
        try {
            Optional<User> existingUserOpt = userRepository.findById(id);
            if (existingUserOpt.isPresent()) {
                User existingUser = existingUserOpt.get();
                existingUser.setUpdatedAt(java.time.LocalDateTime.now());
                if(user.getEmail() != null) {
                    existingUser.setEmail(user.getEmail());
                }
                if(user.getPhone() != null) {
                    existingUser.setPhone(user.getPhone());
                }
                if(user.getRole() != null) {
                    existingUser.setRole(user.getRole());
                }
                if(user.getFullName() != null) {
                    existingUser.setFullName(user.getFullName());
                }
                if(user.getPassword() != null) {
                    existingUser.setPassword(user.getPassword());
                }
                User updatedUser = userRepository.save(existingUser);
                return userMapper.generateUserToUserResponse(updatedUser);
            } else {
                throw new UserException(USER_NOT_FOUND + id);
            }
        } catch (Exception e) {
            throw new UserException("Failed to update user: " + e.getMessage());
        }
    }

    @Override
    public String deleteUser(Long id) {
        try {
            User user = userRepository.findById(id).orElseThrow(() -> new UserException(USER_NOT_FOUND + id));
            userRepository.delete(user);
            return "User deleted successfully";
        } catch (Exception e) {
            throw new UserException("Failed to delete user: " + e.getMessage());
        }
    }

    @Override
    public List<UserResponse> getAllUsers() {
        try {
            List<User> uers = userRepository.findAll();
            if (uers.isEmpty()) {
                throw new UserException("No users found");
            }
            return uers.stream().map(userMapper::generateUserToUserResponse).toList();
        } catch (Exception e) {
            throw new UserException("Failed to fetch users: " + e.getMessage());
        }
    }
}
