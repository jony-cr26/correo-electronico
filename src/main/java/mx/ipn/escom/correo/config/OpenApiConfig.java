package mx.ipn.escom.correo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI correoOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("API de envío de correo")
                .version("1.0.0")
                .description("API REST para enviar correo electrónico con un archivo adjunto mediante SMTP.")
                .contact(new Contact().name("ESCOM - IPN")));
    }
}

