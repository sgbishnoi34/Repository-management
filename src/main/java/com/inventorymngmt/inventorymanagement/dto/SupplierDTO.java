package com.inventorymngmt.inventorymanagement.dto;

import com.inventorymngmt.inventorymanagement.entity.Address;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDTO {
    private Long id;

    @NotEmpty(message = "Supplier name is required")
    private String name;

    @Valid
    private Address address;

    @Valid
    private SupplierDetailDTO supplierDetail;
}
