package ru.rksp.data_service3.dto;

import lombok.Data;

@Data
public class StudentResponse {
    private Long id;
    private String fullName;
    private String passport;
}