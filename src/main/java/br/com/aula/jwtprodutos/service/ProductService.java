package br.com.aula.jwtprodutos.service;

import br.com.aula.jwtprodutos.dto.*;
import br.com.aula.jwtprodutos.entity.ProductEntity;
import br.com.aula.jwtprodutos.exception.ProductNotFoundException;
import br.com.aula.jwtprodutos.repository.ProductRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.List;

/* Service de produtos com autorização por método. */
@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) { this.productRepository = productRepository; }
    public List<ProductEntity> findPublicProducts() { return productRepository.findByActiveTrue(); }
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<ProductEntity> findAll() { return productRepository.findAll(); }
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ProductEntity findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Produto não encontrado com id: " + id));
    }
    @PreAuthorize("hasRole('ADMIN')")
    public ProductEntity create(CreateProductRequest request) {
        return productRepository.save(new ProductEntity(request.getName(), request.getCategory(), request.getPrice()));
    }
    @PreAuthorize("hasRole('ADMIN')")
    public ProductEntity update(Long id, UpdateProductRequest request) {
        ProductEntity product = findById(id);
        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setActive(request.getActive());
        return productRepository.save(product);
    }
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) { productRepository.delete(findById(id)); }
}
