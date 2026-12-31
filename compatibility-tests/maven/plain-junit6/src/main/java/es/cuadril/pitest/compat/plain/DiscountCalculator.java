package es.cuadril.pitest.compat.plain;

public final class DiscountCalculator {
    public int apply(int total) {
        if (total < 0) {
            throw new IllegalArgumentException("total must not be negative");
        }
        if (total > 100) {
            return total - 10;
        }
        return total;
    }
}
