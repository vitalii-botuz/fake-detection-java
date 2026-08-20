package com.fakedetection.dto;

import jakarta.validation.constraints.*;

public record UpdateUserRequest(

        @Email
        @Size(max = 128)
        String email,

        @Size(max = 64)
        String username,

        @Size(max = 64)
        String password,

        @Size(max = 255)
        String avatar,

        @Size(max = 5)
        String status,

        @Size(max = 30)
        String firstName,

        @Size(max = 30)
        String lastName,

        @Positive
        Integer age,

        @Size(min = 1, max = 1)
        String gender,

        @Size(max = 64)
        String address,

        @Pattern(regexp = "\\d{10}")
        String phoneNumber
) {
}
