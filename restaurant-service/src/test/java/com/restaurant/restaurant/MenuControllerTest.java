package com.restaurant.restaurant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class MenuControllerTest {
    @Test
    void returnsMenuPriceAndSupportsUpdates() {
        MenuService service = new MenuService(new InMemoryMenuRepository());

        assertEquals(new BigDecimal("120.0"), service.price("PIZZA"));
        service.updatePrice("PIZZA", new BigDecimal("150.0"));
        assertEquals(new BigDecimal("150.0"), service.price("pizza"));
    }

    @Test
    void rejectsUnknownItem() {
        MenuService service = new MenuService(new InMemoryMenuRepository());

        ItemNotFoundException exception = assertThrows(
                ItemNotFoundException.class,
                () -> service.price("salad"));
        assertEquals(404,
                new MenuExceptionHandler().handleItemNotFound(exception).getStatusCode().value());
    }

    @Test
    void rejectsNonPositivePrice() {
        MenuService service = new MenuService(new InMemoryMenuRepository());

        InvalidPriceException exception = assertThrows(
                InvalidPriceException.class,
                () -> service.updatePrice("pizza", BigDecimal.ZERO));
        assertEquals(400,
                new MenuExceptionHandler().handleInvalidPrice(exception).getStatusCode().value());
    }
}
