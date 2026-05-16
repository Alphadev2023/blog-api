package com.blog.blog_api.article.application;

import com.blog.blog_api.article.application.dto.ArticleRequest;
import com.blog.blog_api.article.application.dto.ArticleResponse;
import com.blog.blog_api.article.domain.Article;
import com.blog.blog_api.article.infrastructure.ArticleRepository;
import com.blog.blog_api.comment.application.dto.CommentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleResponse create(ArticleRequest request) {
        Article article = Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();
        return toResponse(articleRepository.save(article));
    }

    @Transactional(readOnly = true)
    public List<ArticleResponse> findAll() {
        return articleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ArticleResponse findById(Long id) {
        return toResponse(findArticleById(id));
    }

    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = findArticleById(id);
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        return toResponse(articleRepository.save(article));
    }

    public void delete(Long id) {
        findArticleById(id);
        articleRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Article findArticleById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article introuvable : " + id));
    }

    private ArticleResponse toResponse(Article article) {
        List<CommentResponse> comments = article.getComments()
                .stream()
                .map(comment -> CommentResponse.builder()
                        .id(comment.getId())
                        .author(comment.getAuthor())
                        .content(comment.getContent())
                        .createdAt(comment.getCreatedAt())
                        .articleId(article.getId())
                        .build())
                .toList();

        return ArticleResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .content(article.getContent())
                .publishedAt(article.getPublishedAt())
                .commentCount(comments.size())
                .comments(comments)
                .build();
    }
}