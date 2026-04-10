package com.shakhzod.store.repositories;

import com.shakhzod.store.dtos.ProductSummary;
import com.shakhzod.store.dtos.ProductSummaryDTO;
import com.shakhzod.store.entities.Category;
import com.shakhzod.store.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long>, ProductCriteriaRepository, JpaSpecificationExecutor<Product> {
    // Strings
    List<Product> findByName(String name);
    // select * from products where name = ?
    List<Product> findByNameLike(String name);
    // select * from products where name like ?
    List<Product> findByNameNotLike(String name);
    // select * from products where name not like ?
    List<Product> findByNameContaining(String name);
    // select * from products where name in ?
    List<Product> findByNameStartingWith(String name);
    List<Product> findByNameEndingWith(String name);
    List<Product> findByNameEndingWithIgnoreCase(String name);

    // Numbers
    List<Product> findByPrice(BigDecimal price);
    List<Product> findByPriceGreaterThan(BigDecimal price);
    List<Product> findByPriceGreaterThanEqual(BigDecimal price);
    List<Product> findByPriceLessThanEqual(BigDecimal price);
    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);

    // Nullable

    // find by description, if not found - null
    List<Product> findByDescriptionNull();
    // find by description that's not null
    List<Product> findByDescriptionNotNull();

    // Multiple conditions
    List<Product> findByDescriptionNullAndNameNull();

    // Sort (OrderBy)
    List<Product> findByNameOrderByPriceDesc(String name);

    // Limit (Top/First)
    List<Product> findTop5ByNameOrderByPrice(String name);
    List<Product> findFirst5ByNameLikeOrderByPrice(String name);

    // Find products whose prices are in a given range and sorted by name
    // SQL or JPQL(Java Persistence Query Language)

    // SQL query
//    @Query(value = "select * from products p where p.price between :min and :max order by p.name", nativeQuery = true)
//    List<Product> findProducts(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    // SQL query with Stored Function(Procedure)
    @Query(value = "select * from findProductsByPrice(:min, :max)", nativeQuery = true)
    List<Product> findProducts(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    // JPQL query
//    @Query("select p from Product p join p.category where p.price between :min and :max order by p.name")
//    List<Product> findProducts(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    // Procedure query - works well with MySQL
//    @Procedure("findProductsByPrice")
//    List<Product> findProducts(BigDecimal min, BigDecimal max);

    @Query("select count(*) from Product p where p.price between :min and :max")
    long countProducts(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    @Modifying
    @Query("update Product p set p.price = :newPrice where p.category.id = :categoryId")
    void updatePriceByCategory(BigDecimal newPrice, Byte categoryId);

//    @Query("select p from Product p where p.category = :category")
//    List<ProductSummary> findByCategory(@Param("category") Category category);


    // using interface DTO = projection
    @Query("select p.id, p.name from Product p where p.category = :category")
    List<ProductSummary> findByCategory(@Param("category") Category category);

    // using class DTO
//    @Query("select new com.shakhzod.store.dtos.ProductSummaryDTO(p.id, p.name) from Product p where p.category = :category")
//    List<ProductSummaryDTO> findByCategory(@Param("category") Category category);
}
