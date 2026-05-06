package com.example.apiService.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DailyStatsDTO {
    private LocalDate day;
    private Long totalReviews;
}
