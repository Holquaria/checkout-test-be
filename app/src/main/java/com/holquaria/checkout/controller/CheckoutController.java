package com.holquaria.checkout.controller;

import com.holquaria.checkout.model.CheckoutModels.CheckoutRequest;
import com.holquaria.checkout.model.CheckoutModels.Totals;
import com.holquaria.checkout.service.CalculatorService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/checkout", produces = MediaType.APPLICATION_JSON_VALUE)
public class CheckoutController {

    private final CalculatorService calculator;

    public CheckoutController(CalculatorService calculator) {
        this.calculator = calculator;
    }

    @PostMapping(path = "/total", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Totals total(@Valid @RequestBody CheckoutRequest req) {
        return calculator.calculateTotals(req.items(), req.pricingRules());
    }
}
