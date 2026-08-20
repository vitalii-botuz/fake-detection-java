package com.fakedetection.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PaymentRequest(

        @NotNull
        @Positive
        Integer userId,

        @NotNull
        @Positive
        BigDecimal amount,

        @NotBlank
        @Size(min = 3, max = 3)
        String currency,

        @NotBlank
        String description,

        @NotBlank
        String card,

        @NotBlank
        @Pattern(regexp = "^(0[1-9]|1[0-2])$")
        String cardExpMonth,

        @NotBlank
        @Pattern(regexp = "^[0-9]{2}$")
        String cardExpYear
) {
}