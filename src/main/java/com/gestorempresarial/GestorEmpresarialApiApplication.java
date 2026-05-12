/**
 * Clase principal de la API REST
 * Punto de entrada de la aplicación Spring Boot
 * 
 * @author Andres Felipe Corzo Angarita
 * @version 1.0
 */
package com.gestorempresarial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class GestorEmpresarialApiApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GestorEmpresarialApiApplication.class, args);
        System.out.println("========================================");
        System.out.println("  GESTOR EMPRESARIAL API");
        System.out.println("  Servicio de Autenticación");
        System.out.println("========================================");
        System.out.println("  API disponible en: http://localhost:8080");
        System.out.println("  Endpoints:");
        System.out.println("    POST /api/auth/login  - Iniciar sesión");
        System.out.println("    POST /api/auth/register - Registrar usuario");
        System.out.println("========================================");
    }
}