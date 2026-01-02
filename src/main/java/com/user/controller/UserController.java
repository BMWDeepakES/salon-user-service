package com.user.controller;

import com.user.dto.UserRequest;
import com.user.dto.UserResponse;
import com.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Slf4j
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserDetail(@PathVariable Long id) {
        log.info("Getting user details for user id: {}", id);
        UserResponse user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping()
    public ResponseEntity<UserResponse> registerUser(@RequestBody @Valid UserRequest user) {
        log.info("Registering new user with email: {}", user.getEmail());
        UserResponse userResponse = userService.registerUser(user);
        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UserRequest user,
                                        @PathVariable Long id) {
        log.info("Updating user with id: {}", id);
        UserResponse userResponse = userService.updateUser(id,user);
        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        log.info("Deleting user with id: {}", id);
        // Assuming a deleteUser method exists in UserService
        String responseMessage = userService.deleteUser(id);
        return ResponseEntity.ok(responseMessage);
    }

    @GetMapping()
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        log.info("Getting all users");
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}
