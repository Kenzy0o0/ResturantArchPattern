package com.restaurant.restaurant;

import java.math.BigDecimal;
import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class MenuService {
    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public BigDecimal price(String item) {
        String normalizedItem = normalize(item);
        return menuRepository.findPrice(normalizedItem)
                .orElseThrow(() -> new ItemNotFoundException("Item is not on the menu"));
    }

    public void updatePrice(String item, BigDecimal price) {
        if (price.signum() <= 0) {
            throw new InvalidPriceException("Price must be greater than zero");
        }
        menuRepository.save(normalize(item), price);
    }

    private String normalize(String item) {
        return item.toLowerCase(Locale.ROOT);
    }
}
