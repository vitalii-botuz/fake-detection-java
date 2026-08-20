package com.fakedetection.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddCheckRequest(

        @NotNull
        @Positive
        Integer userId,

        @NotBlank
        String userInput,

        @NotBlank
        String checkResult
) {
}