package co.edu.usco.pw.webparqueadero.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.security.*;
import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Sistema de Parqueadero")
                        .version("1.0")
                        .description("API REST para la gestión de entradas y salidas del parqueadero. " +
                                "Permite administrar vehículos, tipos de vehículo y usuarios con " +
                                "control de acceso por roles: ADMINISTRADOR, ACOMODADOR y CLIENTE.")
                        .contact(new Contact()
                                .name("Universidad Surcolombiana")
                                .email("diego.carvajal@usco.edu.co"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .addSecurityItem(new SecurityRequirement().addList("basicAuth"))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("basicAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                                        .description("Autenticación básica HTTP")));
    }
}
