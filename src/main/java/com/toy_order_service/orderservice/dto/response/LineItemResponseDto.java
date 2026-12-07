package com.toy_order_service.orderservice.dto.response;

import com.toy_order_service.orderservice.enums.LineItemType;

import java.math.BigDecimal;
import java.util.UUID;

public record LineItemResponseDto(
        UUID id,
        String name,
        LineItemType type,
        BigDecimal amount
) {
}
