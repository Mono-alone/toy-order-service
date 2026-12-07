package com.toy_order_service.orderservice.dto.request;

import com.toy_order_service.orderservice.enums.LineItemType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record LineItemRequestDto(
        @NotBlank
        @Size(max = 255)
        String name,
        @NotNull
        LineItemType type,
        @NotNull
        @Positive
        @Digits(integer = 19, fraction = 2)
        BigDecimal amount
) {
}
