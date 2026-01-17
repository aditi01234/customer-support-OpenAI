package com.example.supportai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AiRequestDto {
    @NotBlank(message = "Complaint text must not be empty")
    @Size(min = 10, max = 5000, message = "Complaint text must be between 10 and 5000 characters")
    private String text;
}
