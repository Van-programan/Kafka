package com.example.dataService.service;

import com.example.dataService.dto.*;
import com.example.dataService.entity.Movie;
import com.example.dataService.entity.Review;
import com.example.dataService.repository.MovieRepository;
import com.example.dataService.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;

    @Transactional
    public void saveReview(ReviewMessage message) {
        Movie movie = movieRepository.findById(message.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found with ID: " + message.getMovieId()));

        Review review = new Review();
        review.setMovie(movie);
        review.setReviewerName(message.getReviewerName());
        review.setRating(message.getRating());
        review.setReviewDate(LocalDateTime.now());

        reviewRepository.save(review);
    }

    public List<TopReviewersDTO> getTopReviewers() {
        return reviewRepository.findTopFiveReviewersByCountReview();
    }

    public List<DailyStatsDTO> getDailyStats() {
        return reviewRepository.findDailyStats();
    }
}
