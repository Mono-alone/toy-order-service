package com.toy_order_service.orderservice.dto.response;

import com.toy_order_service.orderservice.dto.LineItemDto;
import com.toy_order_service.orderservice.enums.Status;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponseDto(
        UUID id,
        Status status,
        String customer,
        String comment,
        BigDecimal amount,
        List<LineItemDto> lineItems,
        Instant createdAt
) {
}
