package com.restaurant.orders;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class HttpRestaurantMenuClient implements RestaurantMenuClient {
    private final RestTemplate restaurantClient;
    private final String restaurantServiceUrl;

    public HttpRestaurantMenuClient(
            RestTemplate restaurantClient,
            @Value("${restaurant.service.url}") String restaurantServiceUrl) {
        this.restaurantClient = restaurantClient;
        this.restaurantServiceUrl = restaurantServiceUrl;
    }

    @Override
    public Optional<BigDecimal> findPrice(String item) {
        try {
            BigDecimal price = restaurantClient.getForObject(
                    restaurantServiceUrl + "/menu/price?item=" + item,
                    BigDecimal.class);
            if (price == null) {
                throw new RestaurantPriceUnavailableException(
                        "Restaurant service returned no price");
            }
            return Optional.of(price);
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }
}
