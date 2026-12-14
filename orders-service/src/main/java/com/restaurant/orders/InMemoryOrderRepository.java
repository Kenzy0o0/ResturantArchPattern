package com.restaurant.orders;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final List<String> orders = new CopyOnWriteArrayList<>();

    @Override
    public void save(String order) {
        orders.add(order);
    }

    @Override
    public List<String> findAll() {
        return List.copyOf(orders);
    }
}
