package com.inventorymngmt.inventorymanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "warehouses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Warehouse name is required")
    @Column(nullable = false)
    private String name;

    @NotEmpty(message = "Warehouse code is required")
    @Column(unique = true, nullable = false)
    private String code;

    @Embedded
    @Valid
    private Address address;

    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL)
    private List<Stock> stocks = new ArrayList<>();
}
