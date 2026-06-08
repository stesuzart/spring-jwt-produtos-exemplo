package br.com.aula.jwtprodutos.controller;

import br.com.aula.jwtprodutos.dto.*;
import br.com.aula.jwtprodutos.entity.ProductEntity;
import br.com.aula.jwtprodutos.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }
    @GetMapping("/public")
    public ResponseEntity<List<ProductEntity>> publicProducts() { return ResponseEntity.ok(productService.findPublicProducts()); }
    @GetMapping
    public ResponseEntity<List<ProductEntity>> findAll() { return ResponseEntity.ok(productService.findAll()); }
    @GetMapping("/{id}")
    public ResponseEntity<ProductEntity> findById(@PathVariable Long id) { return ResponseEntity.ok(productService.findById(id)); }
    @PostMapping
    public ResponseEntity<ProductEntity> create(@Valid @RequestBody CreateProductRequest request) { return ResponseEntity.ok(productService.create(request)); }
    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity> update(@PathVariable Long id, @Valid @RequestBody UpdateProductRequest request) { return ResponseEntity.ok(productService.update(id, request)); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { productService.delete(id); return ResponseEntity.noContent().build(); }
}
