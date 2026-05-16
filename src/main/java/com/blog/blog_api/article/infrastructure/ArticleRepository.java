package com.blog.blog_api.article.infrastructure;

import com.blog.blog_api.article.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}