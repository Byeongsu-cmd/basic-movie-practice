package org.example.basicmoviepractice.repository;

import org.example.basicmoviepractice.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
