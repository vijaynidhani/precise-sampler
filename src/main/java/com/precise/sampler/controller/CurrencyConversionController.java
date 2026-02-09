package com.precise.sampler.controller;

import com.precise.sampler.currency.model.CurrencyConversionRequest;
import com.precise.sampler.currency.model.CurrencyConversionResponse;
import com.precise.sampler.currency.service.CurrencyConversionFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/currency")
public class CurrencyConversionController {

    private final CurrencyConversionFacade facade;

    public CurrencyConversionController(CurrencyConversionFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/convert")
    public ResponseEntity<CurrencyConversionResponse> convert(
            @RequestParam BigDecimal amount,
            @RequestParam String from,
            @RequestParam String to) {
        CurrencyConversionRequest request = new CurrencyConversionRequest(amount, from, to);
        return ResponseEntity.ok(facade.convert(request));
    }
}
