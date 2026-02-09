package com.precise.sampler.currency.model;

import java.math.BigDecimal;

public record CurrencyConversionResponse(
        BigDecimal amount,
        String from,
        String to,
        BigDecimal rate,
        BigDecimal convertedAmount) {
}
