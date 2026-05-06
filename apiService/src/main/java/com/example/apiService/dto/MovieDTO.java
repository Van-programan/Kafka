package com.example.apiService.dto;

import lombok.Data;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private Integer releaseYear;
    private String genre;
}
