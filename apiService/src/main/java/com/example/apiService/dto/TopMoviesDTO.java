package com.example.apiService.dto;

import lombok.Data;

@Data
public class TopMoviesDTO {
    private Long id;
    private String title;
    private Integer releaseYear;
    private String genre;
    private Double rating;
}
