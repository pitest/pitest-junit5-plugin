package es.cuadril.pitest.compat.springboot;

import org.springframework.stereotype.Service;

@Service
public class DiscountService {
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
