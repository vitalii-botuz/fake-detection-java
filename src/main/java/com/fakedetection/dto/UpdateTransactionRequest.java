package com.fakedetection.dto;

import java.math.BigDecimal;

public record UpdateTransactionRequest(
        Integer orderId,
        BigDecimal amount,
        String currency,
        String status,
        String description,
        String card
) {
}