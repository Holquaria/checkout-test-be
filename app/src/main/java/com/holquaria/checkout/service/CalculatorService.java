package com.holquaria.checkout.service;

import com.holquaria.checkout.model.CheckoutModels.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CalculatorService {

    public Totals calculateTotals(List<ItemQty> items, List<PricingRule> pricingRules) {
        Map<String, PricingRule> rules = pricingRules.stream()
                .collect(Collectors.toMap(PricingRule::sku, r -> r));

        Map<String, Integer> counts = new HashMap<>();
        for (ItemQty iq : items) counts.merge(iq.sku(), iq.qty(), Integer::sum);

        List<LineBreakdown> lines = new ArrayList<>();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            String sku = e.getKey();
            int qty = e.getValue();
            PricingRule rule = rules.get(sku);
            if (rule == null) throw new IllegalArgumentException("Unknown SKU: " + sku);
            lines.add(calcLine(rule, qty));
        }

        lines.sort(Comparator.comparing(LineBreakdown::sku));
        int subtotal = lines.stream().mapToInt(LineBreakdown::lineSubtotal).sum();
        int discount = lines.stream().mapToInt(LineBreakdown::lineDiscount).sum();
        int total = subtotal - discount;
        return new Totals(subtotal, discount, total, lines);
    }

    private LineBreakdown calcLine(PricingRule rule, int qty) {
        if (qty < 0) throw new IllegalArgumentException("Invalid qty for " + rule.sku() + ": " + qty);

        int unit = rule.unitPrice();
        int lineSubtotal = qty * unit;

        int remaining = qty;
        int lineDiscount = 0;
        List<AppliedSpecial> applied = new ArrayList<>();

        // Null-safe and sort on a mutable copy (List.of() is immutable)
        List<Special> specials = rule.specials() == null ? List.of() : rule.specials();
        List<Special> sorted = new ArrayList<>(specials);
        sorted.sort((a, b) -> Integer.compare(b.qty(), a.qty())); // largest bundle first

        for (Special s : sorted) {
            if (s.qty() <= 0) continue;
            int bundles = remaining / s.qty();
            if (bundles > 0) {
                int regularCost = bundles * s.qty() * unit;
                int specialCost = bundles * s.price();
                lineDiscount += (regularCost - specialCost);
                remaining -= bundles * s.qty();
                applied.add(new AppliedSpecial(s.qty(), s.price(), bundles));
            }
        }

        int lineTotal = lineSubtotal - lineDiscount;
        return new LineBreakdown(rule.sku(), qty, unit, applied.isEmpty() ? null : applied,
                lineSubtotal, lineDiscount, lineTotal);
    }
}
