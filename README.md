# Blog API

API REST de gestion d'un blog developpee avec Spring Boot, Spring Data JPA, DDD et Modulith.
Elle permet de publier des articles et d'ajouter des commentaires.

---

## Stack technique

| Technologie | Version | Role |
|---|---|---|
| Java | 21 | Langage principal |
| Spring Boot | 3.5 | Framework principal |
| Spring Data JPA | - | Acces base de donnees |
| H2 Database | En memoire | Base de donnees embarquee |
| Lombok | - | Reduction du code boilerplate |
| SpringDoc OpenAPI | 2.8.8 | Documentation Swagger |
| Maven | 3.8+ | Gestion des dependances |

---

## Architecture
src/main/java/com/blog/blog_api/
+-- config/
|   +-- SwaggerConfig.java               <- Configuration Swagger
|   +-- GlobalExceptionHandler.java      <- Gestion globale des erreurs
|
+-- article/                             <- Bounded Context "Article"
|   +-- domain/
|   |   +-- Article.java                <- Entite JPA
|   +-- application/
|   |   +-- ArticleService.java         <- Logique metier
|   |   +-- dto/
|   |       +-- ArticleRequest.java
|   |       +-- ArticleResponse.java
|   +-- infrastructure/
|   |   +-- ArticleRepository.java
|   +-- presentation/
|       +-- ArticleController.java
|
+-- comment/                             <- Bounded Context "Comment"
+-- domain/
|   +-- Comment.java                 <- Entite JPA
+-- application/
|   +-- CommentService.java          <- Logique metier
|   +-- dto/
|       +-- CommentRequest.java
|       +-- CommentResponse.java
+-- infrastructure/
|   +-- CommentRepository.java
+-- presentation/
+-- CommentController.java

---

## Prerequis

- Java 21+
- Maven 3.8+

---

## Lancer l'application

```bash
./mvnw spring-boot:run -DskipTests
```

L'application demarre sur : http://localhost:8083

---

## Documentation Swagger

URL : http://localhost:8083/swagger-ui/index.html

---

## Console H2

URL : http://localhost:8083/h2-console

| Champ | Valeur |
|---|---|
| JDBC URL | jdbc:h2:mem:blogdb |
| Username | sa |
| Password | laisser vide |

---

## Endpoints disponibles

| Methode | URL | Description |
|---|---|---|
| POST | /api/articles | Creer un article |
| GET | /api/articles | Lister tous les articles |
| GET | /api/articles/{id} | Recuperer un article par ID |
| PUT | /api/articles/{id} | Mettre a jour un article |
| DELETE | /api/articles/{id} | Supprimer un article |
| POST | /api/articles/{id}/comments | Ajouter un commentaire |
| GET | /api/articles/{id}/comments | Lister les commentaires d'un article |

---

## Comment utiliser l'API

### Etape 1 — Creer un article

Ouvrir Swagger sur http://localhost:8083/swagger-ui/index.html

Cliquer sur POST /api/articles → Try it out → coller ce body :

```json
{
  "title": "Mon premier article",
  "content": "Contenu de l'article..."
}
```

Reponse attendue 201 Created :

```json
{
  "id": 1,
  "title": "Mon premier article",
  "content": "Contenu de l'article...",
  "publishedAt": "2026-05-16T10:00:00",
  "commentCount": 0,
  "comments": []
}
```

La date de publication est automatiquement definie a la date courante.

---

### Etape 2 — Lister tous les articles

Cliquer sur GET /api/articles → Try it out → Execute

Reponse attendue 200 OK :

```json
[
  {
    "id": 1,
    "title": "Mon premier article",
    "content": "Contenu de l'article...",
    "publishedAt": "2026-05-16T10:00:00",
    "commentCount": 0,
    "comments": []
  }
]
```

---

### Etape 3 — Ajouter un commentaire

Cliquer sur POST /api/articles/{articleId}/comments → Try it out
Renseigner articleId = 1 → coller ce body :

```json
{
  "author": "Diallo",
  "content": "Super article !"
}
```

Reponse attendue 201 Created :

```json
{
  "id": 1,
  "author": "Diallo",
  "content": "Super article !",
  "createdAt": "2026-05-16T10:05:00",
  "articleId": 1
}
```

---

### Etape 4 — Recuperer un article avec ses commentaires

Cliquer sur GET /api/articles/{id} → Try it out → id = 1 → Execute

Reponse attendue 200 OK :

```json
{
  "id": 1,
  "title": "Mon premier article",
  "content": "Contenu de l'article...",
  "publishedAt": "2026-05-16T10:00:00",
  "commentCount": 1,
  "comments": [
    {
      "id": 1,
      "author": "Diallo",
      "content": "Super article !",
      "createdAt": "2026-05-16T10:05:00",
      "articleId": 1
    }
  ]
}
```

---

### Etape 5 — Mettre a jour un article

Cliquer sur PUT /api/articles/{id} → Try it out → id = 1 → coller ce body :

```json
{
  "title": "Titre modifie",
  "content": "Contenu modifie..."
}
```

---

### Etape 6 — Supprimer un article

Cliquer sur DELETE /api/articles/{id} → Try it out → id = 1 → Execute

Reponse attendue 204 No Content.

La suppression d'un article supprime automatiquement tous ses commentaires associes.

---

## Lancer les tests

```bash
./mvnw test -DskipTests=false
```

Resultat attendu :
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0

### Cas testes

| Classe | Test | Description |
|---|---|---|
| ArticleServiceTest | create_devraitCreerEtRetournerArticleResponse | Creation d'un article |
| ArticleServiceTest | findAll_devraitRetournerTousLesArticles | Liste des articles |
| ArticleServiceTest | findById_devraitRetournerArticleResponse | Recuperation par ID |
| ArticleServiceTest | findById_articleInexistant_devraitLeverException | ID inexistant |
| ArticleServiceTest | update_devraitModifierEtRetournerArticleResponse | Mise a jour |
| ArticleServiceTest | update_articleInexistant_devraitLeverException | Mise a jour ID inexistant |
| ArticleServiceTest | delete_devraitSupprimerArticle | Suppression |
| ArticleServiceTest | delete_articleInexistant_devraitLeverException | Suppression ID inexistant |
| CommentServiceTest | addComment_devraitAjouterEtRetournerCommentResponse | Ajout commentaire |
| CommentServiceTest | addComment_articleInexistant_devraitLeverException | Commentaire article inexistant |
| CommentServiceTest | findByArticleId_devraitRetournerCommentaires | Liste commentaires |
| CommentServiceTest | findByArticleId_articleInexistant_devraitLeverException | Liste article inexistant |