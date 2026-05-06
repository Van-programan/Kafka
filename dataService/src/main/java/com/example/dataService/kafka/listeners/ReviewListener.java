package com.example.dataService.kafka.listeners;

import com.example.dataService.dto.ReviewMessage;
import com.example.dataService.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReviewListener {
    private final ReviewService reviewService;

    @KafkaListener(topics = "reviews-topic", groupId = "review-consumer-group",
            containerFactory = "kafkaListenerContainerFactory")
    public void consume(@Payload ReviewMessage reviewMessage) {
        reviewService.saveReview(reviewMessage);
    }
}
