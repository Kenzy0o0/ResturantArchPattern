package com.restaurant.orders;

public class RestaurantPriceUnavailableException extends RuntimeException {
    public RestaurantPriceUnavailableException(String message) {
        super(message);
    }
}
