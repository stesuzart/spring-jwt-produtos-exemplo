package br.com.aula.jwtprodutos.dto;

import jakarta.validation.constraints.NotBlank;

/* DTO usado no login. */
public class LoginRequest {
    @NotBlank(message = "O usuário é obrigatório")
    private String username;
    @NotBlank(message = "A senha é obrigatória")
    private String password;
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}
