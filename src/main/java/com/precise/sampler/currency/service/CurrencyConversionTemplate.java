package com.precise.sampler.currency.service;

import com.precise.sampler.currency.model.CurrencyConversionRequest;
import com.precise.sampler.currency.model.CurrencyConversionResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class CurrencyConversionTemplate {

    private static final int RATE_SCALE = 6;
    private static final int AMOUNT_SCALE = 4;

    public final CurrencyConversionResponse convert(CurrencyConversionRequest request) {
        validate(request);
        String from = request.from().toUpperCase();
        String to = request.to().toUpperCase();
        BigDecimal rate = resolveRate(from, to);
        BigDecimal converted = request.amount()
                .multiply(rate)
                .setScale(AMOUNT_SCALE, RoundingMode.HALF_UP);
        return new CurrencyConversionResponse(
                request.amount().setScale(AMOUNT_SCALE, RoundingMode.HALF_UP),
                from,
                to,
                rate,
                converted);
    }

    protected abstract BigDecimal resolveRate(String from, String to);

    protected abstract boolean isSupportedCurrency(String code);

    private void validate(CurrencyConversionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request is required");
        }
        if (request.amount() == null) {
            throw new IllegalArgumentException("Amount is required");
        }
        if (request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (request.from() == null || request.from().isBlank()) {
            throw new IllegalArgumentException("From currency is required");
        }
        if (request.to() == null || request.to().isBlank()) {
            throw new IllegalArgumentException("To currency is required");
        }
        String from = request.from().toUpperCase();
        String to = request.to().toUpperCase();
        if (!isSupportedCurrency(from)) {
            throw new IllegalArgumentException("Unsupported from currency: " + from);
        }
        if (!isSupportedCurrency(to)) {
            throw new IllegalArgumentException("Unsupported to currency: " + to);
        }
    }

    protected BigDecimal scaleRate(BigDecimal rate) {
        return rate.setScale(RATE_SCALE, RoundingMode.HALF_UP);
    }
}
