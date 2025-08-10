package org.example.basicmoviepractice.controller;

import lombok.RequiredArgsConstructor;
import org.example.basicmoviepractice.dto.ReviewRequest;
import org.example.basicmoviepractice.dto.ReviewResponse;
import org.example.basicmoviepractice.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> saveReview(
            @PathVariable Long movieId,
            @RequestBody ReviewRequest reviewRequest
    ) {
        return ResponseEntity.ok(reviewService.save(reviewRequest, movieId));
    }

    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<List<ReviewResponse>> getReviews(
            @PathVariable Long movieId
    ) {
        return ResponseEntity.ok(reviewService.findAllByMovieId(movieId));
    }

    @GetMapping("/movies/{movieId}/reviews/{reviewId}")
    public ResponseEntity<ReviewResponse> getReview(
            @PathVariable Long movieId,
            @PathVariable Long reviewId
    ) {
        return ResponseEntity.ok(reviewService.findById(movieId, reviewId));
    }

    @PutMapping("/movies/{movieId}/reviews/{reviewId}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long movieId,
            @PathVariable Long reviewId,
            @RequestBody ReviewRequest reviewRequest
    ) {
        return ResponseEntity.ok(reviewService.update(reviewRequest, movieId, reviewId));
    }
}
