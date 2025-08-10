package org.example.basicmoviepractice.controller;

import lombok.RequiredArgsConstructor;
import org.example.basicmoviepractice.dto.MovieRequest;
import org.example.basicmoviepractice.dto.MovieResponse;
import org.example.basicmoviepractice.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/movies")
    public ResponseEntity<MovieResponse> createMovie(
            @RequestBody MovieRequest movieRequest
    ) {
        return ResponseEntity.ok(movieService.saveMovie(movieRequest));
    }

    @GetMapping("/movies")
    public ResponseEntity<List<MovieResponse>> findAllMovies(){
        return ResponseEntity.ok(movieService.findAll());
    }

    @GetMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> getMovie(
            @PathVariable Long movieId
    ){
        return ResponseEntity.ok(movieService.getMovie(movieId));
    }

    @PutMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long movieId,
            @RequestBody MovieRequest movieRequest
    ){
        return ResponseEntity.ok(movieService.updateMovie(movieId, movieRequest));
    }
}
