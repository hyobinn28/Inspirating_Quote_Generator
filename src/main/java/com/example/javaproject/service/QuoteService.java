package com.example.javaproject.service;

import com.example.javaproject.model.Quote;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

/**
 * Service component that provides random quotes to controllers.  It holds
 * a predefined list of quotes and returns one at random each time
 * {@link #getRandomQuote()} is called.
 */
@Service
public class QuoteService {
    private final List<Quote> quotes = List.of(
            new Quote("The best way to get started is to quit talking and begin doing.", "Walt Disney"),
            new Quote("Don’t let yesterday take up too much of today.", "Will Rogers"),
            new Quote("It’s not whether you get knocked down, it’s whether you get up.", "Vince Lombardi"),
            new Quote("The harder you work for something, the greater you’ll feel when you achieve it.", "Anonymous"),
            new Quote("Dream bigger. Do bigger.", "Anonymous"),
            new Quote("All our dreams can come true, if we have the courage to pursue them.", "Walt Disney"),
            new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
            new Quote("Perfection is not attainable, but if we chase perfection we can catch excellence.", "Vince Lombardi"),
            new Quote("Do the best you can. No one can do more than that", "John Wooden"),
            new Quote("Keep your eyes on the starts, and your feet on the ground.", "Theodore Roosevelt"),
            new Quote("Be yourself; everyone else is already taken.", "Oscar Wilde"),
            new Quote("We accept the love we think we deserve.", "Stephen Chobosky"),
            new Quote("There are only two ways to live your life. One is as though nothing is a miracle. The other is as though everything is a miracle.", "Albert Einstein")
    );

    private final Random random = new Random();

    /**
     * Returns a random quote from the list.
     *
     * @return a randomly selected {@link Quote}
     */
    public Quote getRandomQuote() {
        int index = random.nextInt(quotes.size());
        return quotes.get(index);
    }
}