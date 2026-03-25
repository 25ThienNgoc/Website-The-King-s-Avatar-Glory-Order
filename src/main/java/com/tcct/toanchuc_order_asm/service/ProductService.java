package com.tcct.toanchuc_order_asm.service;

import com.tcct.toanchuc_order_asm.entity.Product;
import com.tcct.toanchuc_order_asm.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Product> getFiltered(String category, Double minPrice, Double maxPrice, String sort) {
        Stream<Product> stream = productRepository.findAll().stream();

        if (category != null && !category.isBlank())
            stream = stream.filter(p -> p.getCategory().equalsIgnoreCase(category));
        if (minPrice != null)
            stream = stream.filter(p -> p.getPriceNew() >= minPrice);
        if (maxPrice != null)
            stream = stream.filter(p -> p.getPriceNew() <= maxPrice);

        if ("price_asc".equals(sort))
            stream = stream.sorted(Comparator.comparingDouble(Product::getPriceNew));
        else if ("price_desc".equals(sort))
            stream = stream.sorted(Comparator.comparingDouble(Product::getPriceNew).reversed());
        else if ("sold".equals(sort))
            stream = stream.sorted(Comparator.comparingInt(Product::getSold).reversed());

        return stream.toList();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
