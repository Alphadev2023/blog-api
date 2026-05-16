package com.blog.blog_api.comment.application;

import com.blog.blog_api.article.application.ArticleService;
import com.blog.blog_api.article.domain.Article;
import com.blog.blog_api.comment.application.dto.CommentRequest;
import com.blog.blog_api.comment.application.dto.CommentResponse;
import com.blog.blog_api.comment.domain.Comment;
import com.blog.blog_api.comment.infrastructure.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleService articleService;

    public CommentResponse addComment(Long articleId, CommentRequest request) {
        Article article = articleService.findArticleById(articleId);
        Comment comment = Comment.builder()
                .author(request.getAuthor())
                .content(request.getContent())
                .article(article)
                .build();
        return toResponse(commentRepository.save(comment));
    }

    public List<CommentResponse> findByArticleId(Long articleId) {
        articleService.findArticleById(articleId);
        return commentRepository.findByArticleId(articleId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private CommentResponse toResponse(Comment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .author(comment.getAuthor())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .articleId(comment.getArticle().getId())
                .build();
    }
}