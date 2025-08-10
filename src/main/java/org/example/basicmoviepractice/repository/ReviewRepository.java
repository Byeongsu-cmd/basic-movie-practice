package org.example.basicmoviepractice.repository;

import org.example.basicmoviepractice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review,Long> {
}
