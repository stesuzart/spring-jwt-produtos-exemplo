package br.com.aula.jwtprodutos.config;

import br.com.aula.jwtprodutos.entity.*;
import br.com.aula.jwtprodutos.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;

/* Cria usuários e produtos iniciais no H2. */
@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initData(UserRepository userRepository, ProductRepository productRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new UserEntity("user", passwordEncoder.encode("user123"), "USER"));
                userRepository.save(new UserEntity("admin", passwordEncoder.encode("admin123"), "ADMIN"));
            }
            if (productRepository.count() == 0) {
                productRepository.save(new ProductEntity("Notebook", "Eletrônicos", new BigDecimal("3500.00")));
                productRepository.save(new ProductEntity("Mouse Gamer", "Eletrônicos", new BigDecimal("150.00")));
                productRepository.save(new ProductEntity("Caderno", "Papelaria", new BigDecimal("25.00")));
            }
        };
    }
}
