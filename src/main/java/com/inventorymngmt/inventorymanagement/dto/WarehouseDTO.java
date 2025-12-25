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
public class WarehouseDTO {
    private Long id;

    @NotEmpty(message = "Warehouse name is required")
    private String name;

    @NotEmpty(message = "Warehouse code is required")
    private String code;

    @Valid
    private Address address;
}
