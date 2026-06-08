package br.com.aula.jwtprodutos.dto;

/* Resposta do login com o token JWT. */
public class LoginResponse {
    private String token;
    private String type;
    public LoginResponse() {}
    public LoginResponse(String token) {
        this.token = token;
        this.type = "Bearer";
    }
    public String getToken() { return token; }
    public String getType() { return type; }
    public void setToken(String token) { this.token = token; }
    public void setType(String type) { this.type = type; }
}
