package com.restaurant.orders;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final RestaurantMenuClient restaurantMenuClient;

    public OrderService(
            OrderRepository orderRepository,
            RestaurantMenuClient restaurantMenuClient) {
        this.orderRepository = orderRepository;
        this.restaurantMenuClient = restaurantMenuClient;
    }

    public String placeOrder(String customer, String item) {
        String normalizedItem = item.toLowerCase(Locale.ROOT);
        BigDecimal price = restaurantMenuClient.findPrice(normalizedItem)
                .orElseThrow(() -> new MenuItemNotFoundException("Item is not on the menu"));

        orderRepository.save(customer + ":" + normalizedItem);
        return "Order for " + normalizedItem + " costs " + price + " EGP";
    }

    public List<String> getOrders() {
        return orderRepository.findAll();
    }
}
