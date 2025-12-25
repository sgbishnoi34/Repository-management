package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Query 2: Find all products supplied by a specific supplier
    List<Product> findBySupplier_Id(Long supplierId);

    // Query 9: Identify products that are completely out-of-stock
    @Query("SELECT p FROM Product p WHERE NOT EXISTS " +
           "(SELECT s FROM Stock s WHERE s.product.id = p.id AND s.quantity > 0)")
    List<Product> findOutOfStockProducts();

    // Query 10: List products that have never been included in an order
    @Query("SELECT p FROM Product p WHERE NOT EXISTS " +
           "(SELECT oi FROM OrderItem oi WHERE oi.product.id = p.id)")
    List<Product> findProductsNeverOrdered();
}
