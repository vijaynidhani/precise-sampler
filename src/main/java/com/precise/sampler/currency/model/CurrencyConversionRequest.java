package com.precise.sampler.currency.model;

import java.math.BigDecimal;

public record CurrencyConversionRequest(BigDecimal amount, String from, String to) {
}
