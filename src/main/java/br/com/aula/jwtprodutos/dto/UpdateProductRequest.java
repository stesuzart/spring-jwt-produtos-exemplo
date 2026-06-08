package br.com.aula.jwtprodutos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/* DTO para atualização de produto. */
public class UpdateProductRequest {
    @NotBlank(message = "O nome é obrigatório")
    private String name;
    @NotBlank(message = "A categoria é obrigatória")
    private String category;
    @NotNull(message = "O preço é obrigatório")
    @Positive(message = "O preço deve ser maior que zero")
    private BigDecimal price;
    @NotNull(message = "O status é obrigatório")
    private Boolean active;
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public Boolean getActive() { return active; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setActive(Boolean active) { this.active = active; }
}
