package com.blog.blog_api.comment.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String author;
    private String content;
    private LocalDateTime createdAt;
    private Long articleId;
}