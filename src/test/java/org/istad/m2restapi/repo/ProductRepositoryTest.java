package org.istad.m2restapi.repo;

import org.istad.m2restapi.model.Product;
import org.istad.m2restapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProducts() {

        List<Product> products = productRepository.findAvailableProduct(
                true,
                10
        );

        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName());
        });
    }
}