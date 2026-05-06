package com.example.apiService.kafka.producers;

import com.example.apiService.dto.ReviewMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReviewProducer {
    private final KafkaTemplate<String, ReviewMessage> kafkaTemplate;

    public void send(ReviewMessage reviewMessage) {
        String partitionKey = reviewMessage.getMovieId().toString();
        kafkaTemplate.send("reviews-topic", partitionKey, reviewMessage);
    }
}
