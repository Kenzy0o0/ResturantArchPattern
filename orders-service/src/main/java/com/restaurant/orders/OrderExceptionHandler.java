package com.restaurant.orders;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class OrderExceptionHandler {
    @ExceptionHandler(MenuItemNotFoundException.class)
    public ResponseEntity<String> handleItemNotFound(MenuItemNotFoundException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(RestaurantPriceUnavailableException.class)
    public ResponseEntity<String> handlePriceUnavailable(
            RestaurantPriceUnavailableException exception) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(exception.getMessage());
    }
}
