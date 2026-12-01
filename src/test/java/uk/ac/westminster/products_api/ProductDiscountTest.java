package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductDiscountTest {
    private double calculateDiscount(double price) {
        if (price >= 100) {
            return price * 0.10;
        }
        return 0;
    }

    @Test
    void shouldNotGiveDiscountBelowLimit() {
        assertEquals(0, calculateDiscount(99.99), 0.001);
    }

    @Test
    void shouldGiveDiscountAtLimit() {
        assertEquals(10, calculateDiscount(100), 0.001);
    }

    @Test
    void shouldGiveDiscountAboveLimit() {
        assertEquals(10.001, calculateDiscount(100.01), 0.001);
    }

}
