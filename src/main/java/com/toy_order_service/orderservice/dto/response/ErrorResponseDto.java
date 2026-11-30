package com.toy_order_service.orderservice.dto.response;

import java.time.Instant;

public record ErrorResponseDto(
        String message,
        String descriptionsError,
        Instant errorTime
) {
}
