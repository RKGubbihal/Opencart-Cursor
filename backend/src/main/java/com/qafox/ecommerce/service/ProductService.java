package com.qafox.ecommerce.service;

import com.qafox.ecommerce.dto.ProductDto;
import com.qafox.ecommerce.entity.Product;
import com.qafox.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<ProductDto> getAllProducts() {
        return productRepository.findByIsActiveTrue()
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrueAndIsActiveTrue()
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndIsActiveTrue(categoryId)
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> searchProducts(String searchTerm) {
        return productRepository.findByNameContainingIgnoreCaseAndIsActiveTrue(searchTerm)
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceRange(minPrice, maxPrice)
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> getInStockProducts() {
        return productRepository.findInStockProducts()
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public List<ProductDto> getDiscountedProducts() {
        return productRepository.findDiscountedProducts()
                .stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }
    
    public Optional<ProductDto> getProductById(Long id) {
        return productRepository.findById(id)
                .filter(Product::getIsActive)
                .map(ProductDto::new);
    }
    
    public Product save(Product product) {
        return productRepository.save(product);
    }
}
