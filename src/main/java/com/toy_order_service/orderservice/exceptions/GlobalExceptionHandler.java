package com.toy_order_service.orderservice.exceptions;

import com.toy_order_service.orderservice.dto.response.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidOrderStateException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidOrderStateException(InvalidOrderStateException e) {
        var error = new ErrorResponseDto("Conflict", e.getMessage(), Instant.now());

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(error);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFoundException(OrderNotFoundException e) {
        var error = new ErrorResponseDto("Not found", e.getMessage(), Instant.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error);
    }

}
