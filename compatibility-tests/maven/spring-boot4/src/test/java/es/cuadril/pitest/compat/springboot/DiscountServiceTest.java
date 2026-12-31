package es.cuadril.pitest.compat.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class DiscountServiceTest {
    @Autowired
    private DiscountService discountService;

    @Test
    void appliesDiscountAboveOneHundred() {
        assertEquals(91, discountService.apply(101));
    }

    @Test
    void doesNotApplyDiscountAtOneHundred() {
        assertEquals(100, discountService.apply(100));
    }

    @Test
    void keepsZero() {
        assertEquals(0, discountService.apply(0));
    }

    @Test
    void rejectsNegativeTotals() {
        assertThrows(IllegalArgumentException.class, () -> discountService.apply(-1));
    }
}
