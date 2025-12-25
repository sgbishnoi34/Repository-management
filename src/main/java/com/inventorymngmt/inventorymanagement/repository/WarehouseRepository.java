package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    // Query 8: Find which warehouses currently hold stock for a specific product
    @Query("SELECT DISTINCT w FROM Warehouse w JOIN w.stocks s " +
           "WHERE s.product.id = :productId AND s.quantity > 0")
    List<Warehouse> findWarehousesWithProductInStock(@Param("productId") Long productId);
}
