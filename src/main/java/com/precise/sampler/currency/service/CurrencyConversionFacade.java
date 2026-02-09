package com.precise.sampler.currency.service;

import com.precise.sampler.currency.model.CurrencyConversionRequest;
import com.precise.sampler.currency.model.CurrencyConversionResponse;
import org.springframework.stereotype.Service;

@Service
public class CurrencyConversionFacade {

    private final CurrencyConversionTemplate template;

    public CurrencyConversionFacade() {
        this.template = new DefaultCurrencyConversionTemplate();
    }

    public CurrencyConversionResponse convert(CurrencyConversionRequest request) {
        return template.convert(request);
    }
}
