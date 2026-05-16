package com.blog.blog_api.article.application.dto;

import com.blog.blog_api.comment.application.dto.CommentResponse;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ArticleResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime publishedAt;
    private int commentCount;
    private List<CommentResponse> comments;
}