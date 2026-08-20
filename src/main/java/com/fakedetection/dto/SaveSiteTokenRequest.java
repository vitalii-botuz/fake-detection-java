package com.fakedetection.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SaveSiteTokenRequest(

        @NotBlank
        String token,

        @NotNull
        Integer userId
) {
}