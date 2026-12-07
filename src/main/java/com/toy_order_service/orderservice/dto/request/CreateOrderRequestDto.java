package com.toy_order_service.orderservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequestDto(
        @NotBlank
        @Size(max = 255)
        String customer,

        @NotEmpty
        List<@NotNull @Valid LineItemRequestDto> lineItems,

        @Size(max = 500)
        String comment
) {
}
