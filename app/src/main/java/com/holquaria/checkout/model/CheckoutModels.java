package com.holquaria.checkout.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public class CheckoutModels {

    public record Special(
            @Min(1) int qty,
            @Min(0) int price
    ) {}

    public record PricingRule(
            @NotBlank String sku,
            @Min(0) int unitPrice,
            List<@Valid Special> specials // may be null; service will treat as empty
    ) {}

    public record ItemQty(
            @NotBlank String sku,
            @Min(0) int qty
    ) {}

    public record CheckoutRequest(
            @NotNull @Size(max = 200) List<@Valid ItemQty> items,
            @NotNull @Size(max = 100) List<@Valid PricingRule> pricingRules
    ) {}

    public record AppliedSpecial(int qty, int price, int bundles) {}

    public record LineBreakdown(
            String sku, int qty, int unitPrice,
            List<AppliedSpecial> specialsApplied,
            int lineSubtotal, int lineDiscount, int lineTotal
    ) {}

    public record Totals(int subtotal, int discount, int total, List<LineBreakdown> lines) {}
}
