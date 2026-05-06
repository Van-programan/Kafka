package com.example.dataService.repository;

import com.example.dataService.dto.DailyStatsDTO;
import com.example.dataService.dto.TopReviewersDTO;
import com.example.dataService.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query(value = "SELECT r.reviewer_name AS reviewerName, " +
            "COUNT(r.id) AS reviewCount FROM reviews r " +
            "GROUP BY r.reviewer_name " +
            "ORDER BY reviewCount DESC LIMIT 5", nativeQuery = true)
    List<TopReviewersDTO> findTopFiveReviewersByCountReview();

    @Query(value = "SELECT DATE(r.review_date) AS day, COUNT(r.id) AS totalReviews " +
            "FROM reviews r " +
            "GROUP BY DATE(r.review_date) " +
            "ORDER BY day DESC", nativeQuery = true)
    List<DailyStatsDTO> findDailyStats();
}
