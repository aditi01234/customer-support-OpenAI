package com.example.supportai.service;

import com.example.supportai.dto.AiRequestDto;
import com.example.supportai.dto.AiResponseDto;

public interface CustomerSupportService {
    AiResponseDto summarize(AiRequestDto dto);
    AiResponseDto correctGrammar(AiRequestDto dto);
}
