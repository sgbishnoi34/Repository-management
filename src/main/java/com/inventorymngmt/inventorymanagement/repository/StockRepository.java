package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    // Query 1: Find stock levels of a product across all warehouses
    List<Stock> findByProduct_Id(Long productId);

    // Query 4: Find low-stock products (where quantity is below a threshold) across warehouses
    @Query("SELECT s FROM Stock s WHERE s.quantity < s.minStockLevel")
    List<Stock> findLowStockProducts();

    // Query 5: Calculate the total stock count for a specific product
    @Query("SELECT COALESCE(SUM(s.quantity), 0) FROM Stock s WHERE s.product.id = :productId")
    Long calculateTotalStockForProduct(@Param("productId") Long productId);

    // Helper: Find stock by product and warehouse
    Optional<Stock> findByProduct_IdAndWarehouse_Id(Long productId, Long warehouseId);
}
