package com.toy_order_service.orderservice.dto;

import com.toy_order_service.orderservice.enums.LineItemType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record LineItemDto(
        @NotBlank
        @Size(max = 255)
        String name,
        @NotNull
        LineItemType type,
        @NotBlank
        @Positive
        BigDecimal amount
) {
}
