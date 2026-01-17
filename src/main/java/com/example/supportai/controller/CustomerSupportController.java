package com.example.supportai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.supportai.dto.AiRequestDto;
import com.example.supportai.dto.AiResponseDto;
import com.example.supportai.service.CustomerSupportService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/support/complaint")
@RequiredArgsConstructor
public class CustomerSupportController {

    private final CustomerSupportService service;

    @PostMapping("/summarize")
    public ResponseEntity<AiResponseDto> summarize(@Valid @RequestBody AiRequestDto dto) {
        return ResponseEntity.ok(service.summarize(dto));
    }

    @PostMapping("/grammar")
    public ResponseEntity<AiResponseDto> grammar(@Valid @RequestBody AiRequestDto dto) {
        return ResponseEntity.ok(service.correctGrammar(dto));
    }
}
