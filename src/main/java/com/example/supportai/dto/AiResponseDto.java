package com.example.supportai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AiResponseDto {
    private String originalText;
    private String aiResponse;
    private AiResponseType type;
}

