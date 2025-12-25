package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Query 7: Count the number of products provided by each supplier
    @Query("SELECT COUNT(p) FROM Product p WHERE p.supplier.id = :supplierId")
    Long countProductsBySupplierId(@Param("supplierId") Long supplierId);
}
