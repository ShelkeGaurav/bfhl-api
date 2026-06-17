package com.bfhl.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bfhlOpenApi() {

        return new OpenAPI()

                .info(
                        new Info()
                                .title("BFHL REST API")
                                .version("1.0.0")
                                .description(
                                        "Campus Hiring Assignment API"
                                )
                                .contact(
                                        new Contact()
                                                .name("Developer")
                                                .email("your-email@gmail.com")
                                )
                )

                .externalDocs(
                        new ExternalDocumentation()
                                .description("API Documentation")
                );
    }
}