package com.example.apiService.controller;

import com.example.apiService.client.DataServiceClient;
import com.example.apiService.dto.*;
import com.example.apiService.kafka.producers.ReviewProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
    private final ReviewProducer reviewProducer;
    private final DataServiceClient dataServiceClient;

    @PostMapping("/reviews")
    public ResponseEntity<String> addReview(@RequestBody ReviewMessage message) {
        reviewProducer.send(message);
        return ResponseEntity.ok("Review sent to Kafka");
    }

    @GetMapping("/reports/top-new-movies")
    public ResponseEntity<List<TopMoviesDTO>> getTopNewMovies() {
        return ResponseEntity.ok(dataServiceClient.getTopNewMovies());
    }

    @GetMapping("/reports/genres")
    public ResponseEntity<List<GenreReportDTO>> getGenreReport() {
        return ResponseEntity.ok(dataServiceClient.getGenreReport());
    }

    @GetMapping("/reports/top-reviewers")
    public ResponseEntity<List<TopReviewersDTO>> getTopReviewers() {
        return ResponseEntity.ok(dataServiceClient.getTopReviewers());
    }

    @GetMapping("/reports/daily-stats")
    public ResponseEntity<List<DailyStatsDTO>> getDailyStats() {
        return ResponseEntity.ok(dataServiceClient.getDailyStats());
    }

    @GetMapping("/movies/genre/{genre}")
    public ResponseEntity<List<MovieDTO>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(dataServiceClient.getByGenre(genre));
    }

    @GetMapping("/movies/title/{title}")
    public ResponseEntity<List<MovieDTO>> getByTitle(@PathVariable String title) {
        return ResponseEntity.ok(dataServiceClient.getByTitle(title));
    }
}
