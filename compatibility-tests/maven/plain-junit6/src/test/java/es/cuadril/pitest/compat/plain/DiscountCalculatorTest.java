package es.cuadril.pitest.compat.plain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountCalculatorTest {
    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void appliesDiscountAboveOneHundred() {
        assertEquals(91, calculator.apply(101));
    }

    @Test
    void doesNotApplyDiscountAtOneHundred() {
        assertEquals(100, calculator.apply(100));
    }

    @Test
    void keepsZero() {
        assertEquals(0, calculator.apply(0));
    }

    @Test
    void rejectsNegativeTotals() {
        assertThrows(IllegalArgumentException.class, () -> calculator.apply(-1));
    }
}
