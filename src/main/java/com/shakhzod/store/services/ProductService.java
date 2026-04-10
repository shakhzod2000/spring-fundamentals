package com.shakhzod.store.services;

import com.shakhzod.store.entities.Product;
import com.shakhzod.store.entities.Category;
import com.shakhzod.store.repositories.CategoryRepository;
import com.shakhzod.store.repositories.ProductCriteriaRepository;
import com.shakhzod.store.repositories.ProductRepository;

import com.shakhzod.store.repositories.UserRepository;
import com.shakhzod.store.repositories.specifications.ProductSpec;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;


@AllArgsConstructor
@Service
public class ProductService {

    private final UserRepository userRepository;
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;


    @Transactional
    public void createProduct() {
        // var category = Category.builder()
        //     .name("Category 1")
        //     .build();
        var category = categoryRepository.findById((byte)1).orElseThrow();
        
        var product = Product.builder()
            .name("Product 2")
            .price(BigDecimal.valueOf(10.0))
            .category(category)
            .build();
        
        productRepository.save(product);
    }

    @Transactional
    public void manageProduct() {
        var user = userRepository.findById(1L).orElseThrow();
        var products = productRepository.findAll();

        products.forEach(user::addFavouriteProduct);
        userRepository.save(user);
    }

    public void updateProduct(Long id, Product product) {
        if (productRepository.existsById(id)) {
            product.setId(id);
            productRepository.save(product);
        }
    }

    @Transactional
    public void updateProductPrices() {
        productRepository.updatePriceByCategory(BigDecimal.valueOf(15), (byte)1);
    }

    public void fetchProducts() {
        var products = productRepository.findProducts(
                BigDecimal.valueOf(1), BigDecimal.valueOf(15));
        products.forEach(System.out::println);
    }

    public void fetchProductsByExample() {
        var product = new Product();
        product.setName("product");

        var matcher = ExampleMatcher.matching()
                .withIncludeNullValues()
                .withIgnorePaths("id", "description")
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        var example = Example.of(product, matcher);
        var products = productRepository.findAll(example);
        products.forEach(System.out::println);
    }

    public void fetchProductsByCriteria() {
        var products = productRepository.findProductsByCriteria("Prod", BigDecimal.valueOf(1), null);
        products.forEach(System.out::println);
    }

    public void fetchProductsBySpecifications(String name, BigDecimal minPrice, BigDecimal maxPrice) {
        // Safe starting point: '1=1' (always true) so we can safely chain .and() without null crashes
        // cb.conjunction() resolves to "... WHERE 1=1" in SQL
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        if (name != null)
            spec = spec.and(ProductSpec.hasName(name));
        if (minPrice != null)
            spec = spec.and(ProductSpec.hasPriceGreaterThanOrEqualTo(minPrice));
        if (maxPrice != null)
            spec = spec.and(ProductSpec.hasPriceLessThanOrEqualTo(maxPrice));

        var products = productRepository.findAll(spec);
        products.forEach(System.out::println);
    }

    public void fetchSortedProducts() {
        var sort = Sort.by("name").ascending().and(
            Sort.by("price").descending()
        );

        var products = productRepository.findAll(sort);
        products.forEach(System.out::println);
    }

    public void fetchPaginatedProducts(Integer pageNumber, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page page = productRepository.findAll(pageRequest);

        var products = page.getContent();
        products.forEach(System.out::println);

        var totalPages = page.getTotalPages();
        var totalElements = page.getTotalElements();
        System.out.println("Total pages: " + totalPages);
        System.out.println("Total elements: " + totalElements);
    }

    public void deleteProduct() {
        productRepository.deleteById(4L);
    }
}
