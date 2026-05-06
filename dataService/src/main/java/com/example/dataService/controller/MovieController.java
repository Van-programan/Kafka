package com.example.dataService.controller;

import com.example.dataService.dto.GenreReportDTO;
import com.example.dataService.dto.TopMoviesDTO;
import com.example.dataService.entity.Movie;
import com.example.dataService.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @GetMapping("/top-new-movies")
    public ResponseEntity<List<TopMoviesDTO>> getTopNewMovies() {
        return ResponseEntity.ok(movieService.getTopNewMovies());
    }

    @GetMapping("/genre-report")
    public ResponseEntity<List<GenreReportDTO>> getGenreReport() {
        return ResponseEntity.ok(movieService.getGenreReport());
    }

    @GetMapping("/filter/genre/{genre}")
    public ResponseEntity<List<Movie>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(movieService.getByGenre(genre));
    }

    @GetMapping("/filter/title/{title}")
    public ResponseEntity<List<Movie>> getByTitle(@PathVariable String title) {
        return ResponseEntity.ok(movieService.getByTitle(title));
    }
}
