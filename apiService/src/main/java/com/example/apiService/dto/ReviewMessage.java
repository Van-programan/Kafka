package com.example.apiService.dto;

import lombok.Data;

@Data
public class ReviewMessage {
    private Long movieId;
    private String reviewerName;
    private Integer rating;
}
