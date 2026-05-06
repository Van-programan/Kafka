package com.example.dataService.controller;

import com.example.dataService.dto.DailyStatsDTO;
import com.example.dataService.dto.TopReviewersDTO;
import com.example.dataService.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {
    public final ReviewService reviewService;

    @GetMapping("/top-reviewers")
    public ResponseEntity<List<TopReviewersDTO>> getTopReviewers() {
        return ResponseEntity.ok(reviewService.getTopReviewers());
    }

    @GetMapping("/daily-stats")
    public ResponseEntity<List<DailyStatsDTO>> getDailyStats() {
        return ResponseEntity.ok(reviewService.getDailyStats());
    }
}
