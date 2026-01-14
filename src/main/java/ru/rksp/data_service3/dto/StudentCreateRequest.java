package ru.rksp.data_service3.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentCreateRequest {
    @NotBlank
    private String fullName;

    @NotBlank
    private String passport;
}