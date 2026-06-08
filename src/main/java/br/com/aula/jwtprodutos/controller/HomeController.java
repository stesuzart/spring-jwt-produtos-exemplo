package br.com.aula.jwtprodutos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/api/public")
    public String publicEndpoint() { return "Endpoint público. Não precisa de token."; }
    @GetMapping("/api/private")
    public String privateEndpoint() { return "Endpoint privado. Token JWT válido."; }
}
