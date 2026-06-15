package com.odontoagenda.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("OdontoAgenda API")
                        .version("1.0.0")
                        .description("API REST para o aplicativo de agendamento de consultas odontológicas OdontoAgenda. " +
                                "Permite o gerenciamento completo de pacientes e consultas.")
                        .contact(new Contact()
                                .name("OdontoAgenda")
                                .email("contato@odontoagenda.com")));
    }
}
