package com.restaurant.restaurant;

import java.math.BigDecimal;
import java.util.Optional;

public interface MenuRepository {
    Optional<BigDecimal> findPrice(String item);

    void save(String item, BigDecimal price);
}
