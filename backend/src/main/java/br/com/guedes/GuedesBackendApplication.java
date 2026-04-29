package br.com.guedes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal do backend.
 *
 * Responsável por iniciar a aplicação Spring Boot.
 * Ao executar esta classe, o Tomcat embutido sobe a API REST.
 */

@SpringBootApplication
public class GuedesBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(GuedesBackendApplication.class, args);
    }
}
