package com.blog.blog_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Blog API")
                        .version("1.0.0")
                        .description("""
                                API REST de gestion d'un blog.
                                
                                ## Fonctionnalites
                                - Creer, lire, mettre a jour et supprimer des articles
                                - Ajouter des commentaires sur les articles
                                - Consulter tous les commentaires d'un article
                                """)
                        .contact(new Contact()
                                .name("Blog API")
                                .email("contact@blog-api.com")));
    }
}