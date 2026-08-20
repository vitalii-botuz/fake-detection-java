package com.fakedetection.dto;

import java.time.LocalDateTime;

public record AddSubscriptionRequest(
        Integer userId,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}