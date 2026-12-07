package com.toy_order_service.orderservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateOrderRequestDto(
        @NotBlank
        @Size(max = 255)
        String customer,

        @Size(max = 500)
        String comment
) {
}