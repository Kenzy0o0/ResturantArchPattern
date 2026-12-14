package com.restaurant.restaurant;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryMenuRepository implements MenuRepository {
    private final Map<String, BigDecimal> menu = new ConcurrentHashMap<>(Map.of(
            "pizza", new BigDecimal("120.0"),
            "burger", new BigDecimal("90.0")));

    @Override
    public Optional<BigDecimal> findPrice(String item) {
        return Optional.ofNullable(menu.get(item));
    }

    @Override
    public void save(String item, BigDecimal price) {
        menu.put(item, price);
    }
}
