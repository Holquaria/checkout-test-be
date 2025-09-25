package com.holquaria.checkout;

import com.holquaria.checkout.model.CheckoutModels.*;
import com.holquaria.checkout.service.CalculatorService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorServiceTest {

    final CalculatorService svc = new CalculatorService();

    List<PricingRule> rules = List.of(
            new PricingRule("A", 50, List.of(new Special(3, 130))),
            new PricingRule("B", 30, List.of(new Special(2, 45))),
            new PricingRule("C", 20, List.of()),
            new PricingRule("D", 15, List.of())
    );

    @Test
    void emptyBasket() {
        Totals t = svc.calculateTotals(List.of(), rules);
        assertEquals(0, t.total());
    }

    @Test
    void simpleSums() {
        Totals t = svc.calculateTotals(List.of(new ItemQty("A", 1), new ItemQty("C", 1)), rules);
        assertEquals(70, t.total()); // 50 + 20
    }

    @Test
    void specialForA() {
        Totals t = svc.calculateTotals(List.of(new ItemQty("A", 3)), rules);
        assertEquals(130, t.total());
    }

    @Test
    void specialForB() {
        Totals t = svc.calculateTotals(List.of(new ItemQty("B", 2)), rules);
        assertEquals(45, t.total());
    }
}
