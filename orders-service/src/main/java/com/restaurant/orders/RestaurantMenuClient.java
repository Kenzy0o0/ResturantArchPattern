package com.restaurant.orders;

import java.math.BigDecimal;
import java.util.Optional;

public interface RestaurantMenuClient {
    Optional<BigDecimal> findPrice(String item);
}
