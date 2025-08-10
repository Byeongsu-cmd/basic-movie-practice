package org.example.basicmoviepractice.dto;

import lombok.Getter;

@Getter
public class ReviewRequest {
    private Long movieId;
    private String content;
}
