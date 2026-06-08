package br.com.aula.jwtprodutos.repository;

import br.com.aula.jwtprodutos.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByActiveTrue();
    List<ProductEntity> findByCategoryContainingIgnoreCase(String category);
}
