package com.example.javaproject.controller;

import com.example.javaproject.model.Quote;
import com.example.javaproject.service.QuoteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller that exposes a single endpoint for retrieving a random quote.
 * When a GET request is made to {@code /quote}, a randomly selected quote is
 * returned as JSON.  The controller depends on {@link QuoteService} to
 * provide the quotes.
 */
@RestController
public class QuoteController {
    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/quote")
    public Quote getQuoteOfTheDay() {
        return quoteService.getRandomQuote();
    }
}