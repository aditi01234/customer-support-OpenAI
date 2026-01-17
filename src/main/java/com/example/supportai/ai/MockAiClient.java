package com.example.supportai.ai;

import org.springframework.stereotype.Component;

@Component
public class MockAiClient {

    public String summarize(String text) {
        return "Customer is complaining about delayed delivery and poor support response.";
    }

    public String correctGrammar(String text) {
        return "The product was delivered late and the support team did not respond properly.";
    }
}
