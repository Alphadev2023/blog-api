package com.blog.blog_api.comment.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CommentRequest {

    @NotBlank(message = "L'auteur est obligatoire")
    private String author;

    @NotBlank(message = "Le contenu est obligatoire")
    private String content;
}