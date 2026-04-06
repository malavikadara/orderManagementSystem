package com.orderManagement.system.exception;

import com.orderManagement.system.entity.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderException.class)
    public ResponseEntity<ErrorResponse> handleOrderException(OrderException ex) {
        ErrorResponse errorResponse =
                new ErrorResponse(LocalDate.now(), ex.getMessage());

        return ResponseEntity.badRequest().body(errorResponse);
    }
    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorResponse> handleOrderException(ProductException ex) {
        ErrorResponse errorResponse =
                new ErrorResponse(LocalDate.now(), ex.getMessage());

        return ResponseEntity.badRequest().body(errorResponse);
    }



}
