package com.golazo.store_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataLoader(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        Category indumentaria = categoryRepository.save(new Category("Indumentaria"));
        Category calzado = categoryRepository.save(new Category("Calzado"));

        productRepository.save(new Product("Camiseta titular", new BigDecimal("45000"), indumentaria));
        productRepository.save(new Product("Botines", new BigDecimal("89000"), calzado));
    }
}