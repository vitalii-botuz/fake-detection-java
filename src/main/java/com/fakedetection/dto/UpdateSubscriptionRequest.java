package com.fakedetection.dto;

import java.time.LocalDateTime;

public record UpdateSubscriptionRequest(
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}