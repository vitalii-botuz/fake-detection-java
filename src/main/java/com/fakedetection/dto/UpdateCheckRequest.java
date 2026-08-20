package com.fakedetection.dto;

public record UpdateCheckRequest(
        String userInput,
        String checkResult
) {
}