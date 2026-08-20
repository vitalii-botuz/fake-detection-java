package com.fakedetection.controller;

import com.fakedetection.dto.RegisterUserRequest;
import com.fakedetection.dto.UpdateUserRequest;
import com.fakedetection.entity.User;
import com.fakedetection.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fakedetection.dto.LoginRequest;
import com.fakedetection.security.JwtService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(
                userService.getUsers()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(
            @PathVariable String email
    ) {
        return ResponseEntity.ok(
                userService.getUserByEmail(email)
        );
    }

    @PostMapping
    public ResponseEntity<User> registerUser(
            @Valid @RequestBody RegisterUserRequest request
    ) {
        User user = userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @Valid @RequestBody LoginRequest request
    ) {
        String token = userService.loginUser(request);

        return ResponseEntity.ok(
                java.util.Map.of("token", token)
        );
    }



    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        User user = userService.updateUser(id, request);

        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Integer id
    ) {
        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}