package com.holquaria.checkout.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CheckoutModels {

    public record Special(@Min(1) int qty, @Min(0) int price) {}

    public record PricingRule(
            @NotBlank String sku,
            @Min(0) int unitPrice,
            List<Special> specials
    ) {}

    public record ItemQty(@NotBlank String sku, @Min(0) int qty) {}

    public record CheckoutRequest(
            @NotNull List<ItemQty> items,
            @NotNull List<PricingRule> pricingRules
    ) {}

    public record AppliedSpecial(int qty, int price, int bundles) {}

    public record LineBreakdown(
            String sku, int qty, int unitPrice,
            List<AppliedSpecial> specialsApplied,
            int lineSubtotal, int lineDiscount, int lineTotal
    ) {}

    public record Totals(int subtotal, int discount, int total, List<LineBreakdown> lines) {}
}
