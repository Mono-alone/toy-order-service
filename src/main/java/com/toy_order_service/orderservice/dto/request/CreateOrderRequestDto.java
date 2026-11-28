package com.toy_order_service.orderservice.dto.request;

import com.toy_order_service.orderservice.dto.LineItemDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequestDto(
        @NotBlank
        @Size(max = 255)
        String customer,

        @NotNull
        List<LineItemDto> lineItems,

        @Size(max = 500)
        String comment
) {
}
