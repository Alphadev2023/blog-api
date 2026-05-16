package com.blog.blog_api.article.presentation;

import com.blog.blog_api.article.application.ArticleService;
import com.blog.blog_api.article.application.dto.ArticleRequest;
import com.blog.blog_api.article.application.dto.ArticleResponse;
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
@RequestMapping("/api/articles")
@RequiredArgsConstructor
@Tag(name = "Articles", description = "CRUD des articles du blog")
public class ArticleController {

    private final ArticleService articleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Creer un article", description = "Cree un nouvel article. La date de publication est automatiquement definie a la date courante.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Article cree avec succes",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ArticleResponse.class),
                            examples = @ExampleObject(value = """
                    {
                      "id": 1,
                      "title": "Mon premier article",
                      "content": "Contenu de l'article...",
                      "publishedAt": "2026-05-16T10:00:00",
                      "commentCount": 0,
                      "comments": []
                    }
                    """))),
            @ApiResponse(responseCode = "400", description = "Donnees invalides", content = @Content())
    })
    public ArticleResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Les informations de l'article",
                    required = true,
                    content = @Content(examples = @ExampleObject(value = """
                {
                  "title": "Mon premier article",
                  "content": "Contenu de l'article..."
                }
                """)))
            @Valid @RequestBody ArticleRequest request) {
        return articleService.create(request);
    }

    @GetMapping
    @Operation(summary = "Lister tous les articles", description = "Retourne tous les articles avec leurs commentaires.")
    @ApiResponse(responseCode = "200", description = "Liste retournee avec succes")
    public List<ArticleResponse> findAll() {
        return articleService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recuperer un article par ID", description = "Retourne un article specifique avec tous ses commentaires.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Article trouve"),
            @ApiResponse(responseCode = "500", description = "Article introuvable", content = @Content())
    })
    public ArticleResponse findById(
            @Parameter(description = "L'identifiant de l'article", example = "1", required = true)
            @PathVariable Long id) {
        return articleService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour un article", description = "Modifie le titre ou le contenu d'un article existant.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Article mis a jour avec succes"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides", content = @Content()),
            @ApiResponse(responseCode = "500", description = "Article introuvable", content = @Content())
    })
    public ArticleResponse update(
            @Parameter(description = "L'identifiant de l'article", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Les nouvelles informations de l'article",
                    content = @Content(examples = @ExampleObject(value = """
                {
                  "title": "Titre modifie",
                  "content": "Contenu modifie..."
                }
                """)))
            @Valid @RequestBody ArticleRequest request) {
        return articleService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un article", description = "Supprime definitivement un article et tous ses commentaires associes.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Article supprime avec succes"),
            @ApiResponse(responseCode = "500", description = "Article introuvable", content = @Content())
    })
    public void delete(
            @Parameter(description = "L'identifiant de l'article", example = "1", required = true)
            @PathVariable Long id) {
        articleService.delete(id);
    }
}