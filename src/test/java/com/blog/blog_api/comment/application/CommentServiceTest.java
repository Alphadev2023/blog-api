package com.blog.blog_api.comment.application;

import com.blog.blog_api.article.application.ArticleService;
import com.blog.blog_api.article.domain.Article;
import com.blog.blog_api.comment.application.dto.CommentRequest;
import com.blog.blog_api.comment.application.dto.CommentResponse;
import com.blog.blog_api.comment.domain.Comment;
import com.blog.blog_api.comment.infrastructure.CommentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private ArticleService articleService;

    @InjectMocks
    private CommentService commentService;

    private Article article;
    private Comment comment;
    private CommentRequest request;

    @BeforeEach
    void setUp() {
        article = Article.builder()
                .id(1L)
                .title("Mon premier article")
                .content("Contenu de l'article")
                .publishedAt(LocalDateTime.now())
                .comments(new ArrayList<>())
                .build();

        comment = Comment.builder()
                .id(1L)
                .author("Diallo")
                .content("Super article !")
                .createdAt(LocalDateTime.now())
                .article(article)
                .build();

        request = new CommentRequest();
        request.setAuthor("Diallo");
        request.setContent("Super article !");
    }

    @Test
    void addComment_devraitAjouterEtRetournerCommentResponse() {
        when(articleService.findArticleById(1L)).thenReturn(article);
        when(commentRepository.save(any(Comment.class))).thenReturn(comment);

        CommentResponse response = commentService.addComment(1L, request);

        assertThat(response).isNotNull();
        assertThat(response.getAuthor()).isEqualTo("Diallo");
        assertThat(response.getContent()).isEqualTo("Super article !");
        assertThat(response.getArticleId()).isEqualTo(1L);
        verify(commentRepository, times(1)).save(any(Comment.class));
    }

    @Test
    void addComment_articleInexistant_devraitLeverException() {
        when(articleService.findArticleById(99L))
                .thenThrow(new RuntimeException("Article introuvable : 99"));

        assertThatThrownBy(() -> commentService.addComment(99L, request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Article introuvable");

        verify(commentRepository, never()).save(any(Comment.class));
    }

    @Test
    void findByArticleId_devraitRetournerCommentaires() {
        when(articleService.findArticleById(1L)).thenReturn(article);
        when(commentRepository.findByArticleId(1L)).thenReturn(List.of(comment));

        List<CommentResponse> responses = commentService.findByArticleId(1L);

        assertThat(responses).hasSize(1);
        assertThat(responses.get(0).getAuthor()).isEqualTo("Diallo");
        assertThat(responses.get(0).getArticleId()).isEqualTo(1L);
        verify(commentRepository, times(1)).findByArticleId(1L);
    }

    @Test
    void findByArticleId_articleInexistant_devraitLeverException() {
        when(articleService.findArticleById(99L))
                .thenThrow(new RuntimeException("Article introuvable : 99"));

        assertThatThrownBy(() -> commentService.findByArticleId(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Article introuvable");

        verify(commentRepository, never()).findByArticleId(any());
    }
}