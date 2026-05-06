package com.example.dataService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenreReportDTO {
    private String genre;
    private Long countMovies;
}
