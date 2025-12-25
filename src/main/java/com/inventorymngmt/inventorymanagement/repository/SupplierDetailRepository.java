package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.SupplierDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierDetailRepository extends JpaRepository<SupplierDetail, Long> {
}
