package com.example.supportai.service;

import com.example.supportai.ai.MockAiClient;
import com.example.supportai.dto.AiResponseType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.example.supportai.ai.AiClient;
import com.example.supportai.dto.AiRequestDto;
import com.example.supportai.dto.AiResponseDto;
import com.example.supportai.exception.AiServiceException;

import lombok.RequiredArgsConstructor;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerSupportServiceImpl implements CustomerSupportService {

    private final AiClient aiClient;
    private final MockAiClient mockAiClient;

    public AiResponseDto summarize(AiRequestDto dto) {
        validate(dto);

        try {
            String aiResult = aiClient.summarize(dto.getText());
            log.info("OpenAI used successfully");
            return new AiResponseDto(dto.getText(), aiResult, AiResponseType.SUMMARY_OPENAI);
        } catch (Exception ex) {
            // fallback
            String fallback = mockAiClient.summarize(dto.getText());
            log.warn("OpenAI failed, falling back to MockAI: {}", ex.getMessage());
            return new AiResponseDto(dto.getText(), fallback, AiResponseType.SUMMARY_MOCK);
        }
            }

    public AiResponseDto correctGrammar(AiRequestDto dto) {
        validate(dto);

        try {
            String aiResult = aiClient.correctGrammar(dto.getText());
            log.info("OpenAI used successfully");
            return new AiResponseDto(dto.getText(), aiResult, AiResponseType.GRAMMAR_OPENAI);
        } catch (Exception ex) {
            // fallback
            String fallback = mockAiClient.correctGrammar(dto.getText());
            log.warn("OpenAI failed, falling back to MockAI: {}", ex.getMessage());
            return new AiResponseDto(dto.getText(), fallback, AiResponseType.GRAMMAR_MOCK);
        }
    }

    private void validate(AiRequestDto dto) {
        if (dto == null || dto.getText() == null) {
            throw new AiServiceException("Request body cannot be null");
        }
    }
}

