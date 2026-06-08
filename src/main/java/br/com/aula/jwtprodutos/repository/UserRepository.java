package br.com.aula.jwtprodutos.repository;

import br.com.aula.jwtprodutos.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/* Repository usado pelo UserDetailsService para buscar usuários no banco. */
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}
