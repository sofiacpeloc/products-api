package com.hackerrank.productcatalog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

        @Value("${spring.application.name:Product Catalog API}")
        private String applicationName;

        @Bean
        public OpenAPI productCatalogOpenAPI() {
                return new OpenAPI()
                                .info(new Info()
                                                .title("Product Catalog API")
                                                .description("""
                                                                RESTful API for consulting and comparing product catalog.

                                                                ## Features
                                                                - Search products by ID
                                                                - Compare products by ID
                                                                - Comprehensive error handling

                                                                ## Authentication
                                                                Currently, this API does not require authentication.
                                                                """)
                                                .version("v1.0.0")
                                                .contact(new Contact()
                                                                .name("Sofia Peloc")
                                                                .email("sofiacpeloc@gmail.com")
                                                                .url("https://github.com/sofiacpeloc"))
                                                .license(new License()
                                                                .name("Apache 2.0")
                                                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                                .servers(List.of(
                                                new Server()
                                                                .url("http://localhost:8080")
                                                                .description("Development server")))
                                .tags(List.of(
                                                new Tag()
                                                                .name("Products")
                                                                .description("Operations related to product catalog"),
                                                new Tag()
                                                                .name("Health")
                                                                .description("Health check endpoint")));
        }
}