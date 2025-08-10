package org.example.basicmoviepractice.repository;

import org.example.basicmoviepractice.entity.Movie;
import org.example.basicmoviepractice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByMovie(Movie movie);

    Optional<Review> findByMovieIdAndId(Long movieId, Long Id);
}
