package com.precise.sampler.currency.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Set;

public class DefaultCurrencyConversionTemplate extends CurrencyConversionTemplate {

    private static final Map<String, BigDecimal> UNITS_PER_USD = Map.of(
            "USD", new BigDecimal("1.00"),
            "INR", new BigDecimal("83.00"),
            "CAD", new BigDecimal("1.35"),
            "AUD", new BigDecimal("1.52"),
            "AED", new BigDecimal("3.67")
    );

    private static final Set<String> SUPPORTED = UNITS_PER_USD.keySet();

    @Override
    protected BigDecimal resolveRate(String from, String to) {
        BigDecimal fromRate = UNITS_PER_USD.get(from);
        BigDecimal toRate = UNITS_PER_USD.get(to);
        BigDecimal rate = toRate.divide(fromRate, 8, RoundingMode.HALF_UP);
        return scaleRate(rate);
    }

    @Override
    protected boolean isSupportedCurrency(String code) {
        return SUPPORTED.contains(code);
    }
}
