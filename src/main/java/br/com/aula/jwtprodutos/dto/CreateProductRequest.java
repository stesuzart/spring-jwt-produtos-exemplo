package br.com.aula.jwtprodutos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/* DTO para criação de produto. */
public class CreateProductRequest {
    @NotBlank(message = "O nome é obrigatório")
    private String name;
    @NotBlank(message = "A categoria é obrigatória")
    private String category;
    @NotNull(message = "O preço é obrigatório")
    @Positive(message = "O preço deve ser maior que zero")
    private BigDecimal price;
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
