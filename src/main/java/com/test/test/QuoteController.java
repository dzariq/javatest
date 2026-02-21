package com.test.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Random;

@RestController
public class QuoteController {

    private final List<String> quotes = List.of(
            "Believe you can and you're halfway there.",
            "The secret of getting ahead is getting started.",
            "It always seems impossible until it's done."
    );

    @GetMapping("/quote")
    public String getQuote() {
        return quotes.get(new Random().nextInt(quotes.size()));
    }
}