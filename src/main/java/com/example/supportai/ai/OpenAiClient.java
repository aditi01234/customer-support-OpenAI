package com.example.supportai.ai;

import com.example.supportai.exception.AiServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Primary
public class OpenAiClient implements AiClient {

    @Value("${openai.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    @Override
    public String summarize(String text) {
        return callOpenAi("Summarize this customer complaint:\n" + text);
    }

    @Override
    public String correctGrammar(String text) {
        return callOpenAi("Correct the grammar of this text:\n" + text);
    }

    private String callOpenAi(String prompt) {

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            // Build request body using Map (avoids JSON syntax issues)
            Map<String, Object> body = new HashMap<>();
            body.put("model", "gpt-4o-mini");

            List<Map<String, String>> messages = new ArrayList<>();
            Map<String, String> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", prompt);
            messages.add(message);

            body.put("messages", messages);
            body.put("temperature", 0.3);

            HttpEntity<Map<String, Object>> request =
                    new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    OPENAI_URL,
                    request,
                    Map.class
            );

            // Extract AI response text
            Map<?, ?> responseBody = response.getBody();
            List<?> choices = (List<?>) responseBody.get("choices");
            Map<?, ?> firstChoice = (Map<?, ?>) choices.get(0);
            Map<?, ?> messageObj = (Map<?, ?>) firstChoice.get("message");

            return messageObj.get("content").toString();

        } catch (Exception e) {
            throw new AiServiceException("Failed to call OpenAI API: " + e.getMessage());
        }
    }
}
