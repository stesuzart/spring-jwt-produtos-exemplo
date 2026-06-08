package br.com.aula.jwtprodutos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Classe principal da aplicação.
 *
 * Nesta aula, a aplicação usa:
 * - Spring Security
 * - JWT
 * - H2
 * - UserDetails
 * - UserDetailsService
 * - CRUD de produtos
 */
@SpringBootApplication
public class JwtProdutosApplication {
    public static void main(String[] args) {
        SpringApplication.run(JwtProdutosApplication.class, args);
    }
}
