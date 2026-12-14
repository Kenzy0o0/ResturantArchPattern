package com.restaurant.orders;

import java.util.List;

public interface OrderRepository {
    void save(String order);

    List<String> findAll();
}
