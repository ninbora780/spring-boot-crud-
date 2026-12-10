package org.istad.m2restapi.service.impl;
import lombok.RequiredArgsConstructor;
import org.istad.m2restapi.model.Product;
import org.istad.m2restapi.repository.ProductRepository;
import org.istad.m2restapi.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    @Override
    public List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProduct(isAvailable, quantity);
    }
}