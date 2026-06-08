# 🔐🛒 Spring JWT + H2 + Produtos

Projeto exemplo desenvolvido para a disciplina de **Programação Web II** 💚

Este projeto demonstra como evoluir uma API Spring Boot com Spring Security para autenticação baseada em **JWT**.

---

# 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Security
- Spring Data JPA
- H2 Database
- Bean Validation
- BCrypt
- JWT
- JJWT
- Gradle
- Postman

---

# 📚 Conceitos praticados

- [x] Autenticação com JWT
- [x] Authorization Header
- [x] Bearer Token
- [x] Stateless Authentication
- [x] Claims
- [x] Roles dentro do token
- [x] Spring Security Filter
- [x] UserDetails
- [x] UserDetailsService
- [x] H2 Database
- [x] BCrypt
- [x] CRUD protegido por roles

---

# 🔄 Fluxo da autenticação JWT

```text
1. Usuário chama POST /auth/login
2. API valida username e password
3. API gera um JWT
4. Cliente guarda o JWT
5. Cliente envia o JWT nas próximas requisições
6. JwtAuthenticationFilter valida o token
7. Spring Security libera ou bloqueia o acesso
```

---

# 👤 Usuários criados automaticamente

| Usuário | Senha | Role |
|---|---|---|
| `user` | `user123` | `USER` |
| `admin` | `admin123` | `ADMIN` |

---

# 🗄️ H2 Console

Acesse:

```text
http://localhost:8080/h2-console
```

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:jwtproductsdb` |
| User Name | `sa` |
| Password | vazio |

---

# ▶️ Como executar

```bash
./gradlew bootRun
```

Windows:

```bash
gradlew.bat bootRun
```

---

# 🧪 Testando no Postman

## Login

```http
POST http://localhost:8080/auth/login
```

Body:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Resposta:

```json
{
  "token": "eyJhbGc...",
  "type": "Bearer"
}
```

## Usando o token

No Postman:

```text
Authorization > Type: Bearer Token
```

Cole o token recebido no login.

---

# 🌐 Endpoints públicos

```http
GET http://localhost:8080/api/public
GET http://localhost:8080/api/products/public
```

---

# 🔒 Endpoints protegidos

Exigem JWT válido:

```http
GET http://localhost:8080/api/private
GET http://localhost:8080/api/products
GET http://localhost:8080/api/products/1
```

---

# 👑 Endpoints ADMIN

Exigem token de usuário ADMIN:

```http
POST http://localhost:8080/api/products
PUT http://localhost:8080/api/products/1
DELETE http://localhost:8080/api/products/1
```

---

# 💜 Observação final

Este projeto fecha a evolução do módulo:

```text
REST → DTO → Service → Repository → H2 → Spring Security → JWT
```

Uma API com JWT se aproxima muito mais de aplicações REST reais, principalmente em cenários com frontend separado, mobile apps e microsserviços.
