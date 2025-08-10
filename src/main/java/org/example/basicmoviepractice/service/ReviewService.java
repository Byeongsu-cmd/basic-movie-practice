package org.example.basicmoviepractice.service;

import lombok.RequiredArgsConstructor;
import org.example.basicmoviepractice.dto.ReviewRequest;
import org.example.basicmoviepractice.dto.ReviewResponse;
import org.example.basicmoviepractice.entity.Movie;
import org.example.basicmoviepractice.entity.Review;
import org.example.basicmoviepractice.repository.MovieRepository;
import org.example.basicmoviepractice.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    @Transactional
    public ReviewResponse save(ReviewRequest reviewRequest, Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 하지 않는 아이디입니다.")
        );
        Review review = new Review(
                reviewRequest.getContent(),
                movie
        );
        Review savedReview = reviewRepository.save(review);
        return new ReviewResponse(
                savedReview.getId(),
                savedReview.getContent()
        );
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> findAllByMovieId(Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("존재하지 하지 않는 아이디입니다.")
        );
        List<Review> movies = reviewRepository.findAllByMovie(movie);
        List<ReviewResponse> reviewResponses = new ArrayList<>();
        for (Review review : movies) {
            reviewResponses.add(new ReviewResponse(
                    review.getId(),
                    review.getContent()
            ));
        }
        return reviewResponses;
    }

    @Transactional(readOnly = true)
    public ReviewResponse findById(Long movieId, Long reviewId) {
        Review review = reviewRepository.findByMovieIdAndId(movieId, reviewId).orElseThrow(
                () -> new IllegalArgumentException("리뷰가 존재하지 않습니다.")
        );
        return new ReviewResponse(
                review.getId(),
                review.getContent()
        );
    }

    @Transactional
    public ReviewResponse update(ReviewRequest reviewRequest, Long movieId, Long reviewId) {
        Review review = reviewRepository.findByMovieIdAndId(movieId, reviewId).orElseThrow(
                () -> new IllegalArgumentException("리뷰가 존재하지 않습니다.")
        );
        review.reviewUpdate(reviewRequest.getContent(), review.getMovie());
        return new ReviewResponse(
                review.getId(),
                review.getContent()
        );
    }
}
