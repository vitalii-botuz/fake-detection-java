package com.fakedetection.dto;

import jakarta.validation.constraints.*;

public record RegisterUserRequest(

        @NotBlank
        @Email
        @Size(max = 128)
        String email,

        @NotBlank
        @Size(max = 64)
        String username,

        @NotBlank
        @Size(max = 64)
        String password,

        @Size(max = 255)
        String avatar,

        @NotBlank
        @Size(max = 5)
        String status,

        @NotBlank
        @Size(max = 30)
        String firstName,

        @NotBlank
        @Size(max = 30)
        String lastName,

        @Positive
        Integer age,

        @Size(min = 1, max = 1)
        String gender,

        @NotBlank
        @Size(max = 64)
        String address,

        @NotBlank
        @Pattern(regexp = "\\d{10}")
        String phoneNumber
) {
}