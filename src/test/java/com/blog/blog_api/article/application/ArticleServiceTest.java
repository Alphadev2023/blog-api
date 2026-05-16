package com.blog.blog_api.article.application;

import com.blog.blog_api.article.application.dto.ArticleRequest;
import com.blog.blog_api.article.application.dto.ArticleResponse;
import com.blog.blog_api.article.domain.Article;
import com.blog.blog_api.article.infrastructure.ArticleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    private ArticleRepository articleRepository;

    @InjectMocks
    private ArticleService articleService;

    private Article article;
    private ArticleRequest request;

    @BeforeEach
    void setUp() {
        article = Article.builder()
                .id(1L)
                .title("Mon premier article")
                .content("Contenu de l'article")
                .publishedAt(LocalDateTime.now())
                .comments(new ArrayList<>())
                .build();

        request = new ArticleRequest();
        request.setTitle("Mon premier article");
        request.setContent("Contenu de l'article");
    }

    @Test
    void create_devraitCreerEtRetournerArticleResponse() {
        when(articleRepository.save(any(Article.class))).thenReturn(article);

        ArticleResponse response = articleService.create(request);

        assertThat(response).isNotNull();
        assertThat(response.getTitle()).isEqualTo("Mon premier article");
        assertThat(response.getContent()).isEqualTo("Contenu de l'article");
        assertThat(response.getCommentCount()).isEqualTo(0);
        verify(articleRepository, times(1)).save(any(Article.class));
    }

    @Test
    void findAll_devraitRetournerTousLesArticles() {
        when(articleRepository.findAll()).thenReturn(List.of(article));

        List<ArticleResponse> responses = articleService.findAll();

        assertThat(responses).hasSize(1);
        assertThat(responses.get(0).getTitle()).isEqualTo("Mon premier article");
        verify(articleRepository, times(1)).findAll();
    }

    @Test
    void findById_devraitRetournerArticleResponse() {
        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));

        ArticleResponse response = articleService.findById(1L);

        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getTitle()).isEqualTo("Mon premier article");
        verify(articleRepository, times(1)).findById(1L);
    }

    @Test
    void findById_articleInexistant_devraitLeverException() {
        when(articleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> articleService.findById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Article introuvable");
    }

    @Test
    void update_devraitModifierEtRetournerArticleResponse() {
        ArticleRequest updateRequest = new ArticleRequest();
        updateRequest.setTitle("Titre modifie");
        updateRequest.setContent("Contenu modifie");

        Article articleMaj = Article.builder()
                .id(1L)
                .title("Titre modifie")
                .content("Contenu modifie")
                .publishedAt(LocalDateTime.now())
                .comments(new ArrayList<>())
                .build();

        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));
        when(articleRepository.save(any(Article.class))).thenReturn(articleMaj);

        ArticleResponse response = articleService.update(1L, updateRequest);

        assertThat(response.getTitle()).isEqualTo("Titre modifie");
        assertThat(response.getContent()).isEqualTo("Contenu modifie");
        verify(articleRepository, times(1)).save(any(Article.class));
    }

    @Test
    void update_articleInexistant_devraitLeverException() {
        when(articleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> articleService.update(99L, request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Article introuvable");

        verify(articleRepository, never()).save(any(Article.class));
    }

    @Test
    void delete_devraitSupprimerArticle() {
        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));
        doNothing().when(articleRepository).deleteById(1L);

        articleService.delete(1L);

        verify(articleRepository, times(1)).deleteById(1L);
    }

    @Test
    void delete_articleInexistant_devraitLeverException() {
        when(articleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> articleService.delete(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Article introuvable");

        verify(articleRepository, never()).deleteById(any());
    }
}