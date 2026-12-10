package org.istad.m2restapi.service;
import org.istad.m2restapi.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);
}