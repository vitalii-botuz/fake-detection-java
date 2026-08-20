package com.fakedetection.service;

import com.fakedetection.dto.RegisterUserRequest;
import com.fakedetection.dto.UpdateUserRequest;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.fakedetection.dto.LoginRequest;
import com.fakedetection.security.JwtService;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public UserService(
            UserRepository userRepository,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );
    }

    public User registerUser(RegisterUserRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setEmail(request.email());
        user.setUsername(request.username());
        user.setPassword(request.password());
        user.setAvatar(request.avatar());
        user.setStatus(request.status());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setAge(request.age());
        user.setGender(request.gender());
        user.setAddress(request.address());
        user.setPhoneNumber(request.phoneNumber());

        return userRepository.save(user);
    }

    public User updateUser(
            Integer id,
            UpdateUserRequest request
    ) {
        User user = getUserById(id);

        if (request.email() != null) {
            user.setEmail(request.email());
        }

        if (request.username() != null) {
            user.setUsername(request.username());
        }

        if (request.password() != null) {
            user.setPassword(request.password());
        }

        if (request.avatar() != null) {
            user.setAvatar(request.avatar());
        }

        if (request.status() != null) {
            user.setStatus(request.status());
        }

        if (request.firstName() != null) {
            user.setFirstName(request.firstName());
        }

        if (request.lastName() != null) {
            user.setLastName(request.lastName());
        }

        if (request.age() != null) {
            user.setAge(request.age());
        }

        if (request.gender() != null) {
            user.setGender(request.gender());
        }

        if (request.address() != null) {
            user.setAddress(request.address());
        }

        if (request.phoneNumber() != null) {
            user.setPhoneNumber(request.phoneNumber());
        }

        return userRepository.save(user);
    }

    public String loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() ->
                        new IllegalArgumentException("Wrong password")
                );

        if (!user.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Wrong password");
        }

        return jwtService.generateToken(user.getEmail());
    }

    public void deleteUser(Integer id) {
        User user = getUserById(id);

        userRepository.delete(user);
    }
}