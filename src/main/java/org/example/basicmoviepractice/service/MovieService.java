package org.example.basicmoviepractice.service;

import lombok.RequiredArgsConstructor;
import org.example.basicmoviepractice.dto.MovieRequest;
import org.example.basicmoviepractice.dto.MovieResponse;
import org.example.basicmoviepractice.entity.Movie;
import org.example.basicmoviepractice.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    @Transactional
    public MovieResponse saveMovie(MovieRequest movieRequest) {
        Movie movie = new Movie(movieRequest.getTitle());
        Movie movies = movieRepository.save(movie);
        return new MovieResponse(
                movies.getId(),
                movies.getTitle()
        );
    }

    @Transactional(readOnly = true)
    public List<MovieResponse> findAll() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getTitle()
                )).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse getMovie(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("아이디를 찾을 수 없습니다.")
        );
        return new MovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }

    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest movieRequest) {
        Movie movie = movieRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("아이디를 찾을 수 없습니다.")
        );
        movie.update(movieRequest.getTitle());
        return new MovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }
}
