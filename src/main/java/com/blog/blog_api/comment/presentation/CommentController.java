package com.blog.blog_api.comment.presentation;

import com.blog.blog_api.comment.application.CommentService;
import com.blog.blog_api.comment.application.dto.CommentRequest;
import com.blog.blog_api.comment.application.dto.CommentResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles/{articleId}/comments")
@RequiredArgsConstructor
@Tag(name = "Commentaires", description = "Gestion des commentaires sur les articles")
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un commentaire", description = "Ajoute un commentaire sur un article specifique.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Commentaire ajoute avec succes",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CommentResponse.class),
                            examples = @ExampleObject(value = """
                    {
                      "id": 1,
                      "author": "Diallo",
                      "content": "Super article !",
                      "createdAt": "2026-05-16T10:05:00",
                      "articleId": 1
                    }
                    """))),
            @ApiResponse(responseCode = "400", description = "Donnees invalides", content = @Content()),
            @ApiResponse(responseCode = "500", description = "Article introuvable", content = @Content())
    })
    public CommentResponse addComment(
            @Parameter(description = "L'identifiant de l'article", example = "1", required = true)
            @PathVariable Long articleId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Les informations du commentaire",
                    required = true,
                    content = @Content(examples = @ExampleObject(value = """
                {
                  "author": "Diallo",
                  "content": "Super article !"
                }
                """)))
            @Valid @RequestBody CommentRequest request) {
        return commentService.addComment(articleId, request);
    }

    @GetMapping
    @Operation(summary = "Lister les commentaires d'un article", description = "Retourne tous les commentaires associes a un article specifique.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des commentaires retournee avec succes"),
            @ApiResponse(responseCode = "500", description = "Article introuvable", content = @Content())
    })
    public List<CommentResponse> findByArticleId(
            @Parameter(description = "L'identifiant de l'article", example = "1", required = true)
            @PathVariable Long articleId) {
        return commentService.findByArticleId(articleId);
    }
}