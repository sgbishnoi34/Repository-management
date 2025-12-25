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
@Table(name = "suppliers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Supplier name is required")
    @Column(nullable = false)
    private String name;

    @Embedded
    @Valid
    private Address address;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "supplier_detail_id", referencedColumnName = "id")
    private SupplierDetail supplierDetail;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();
}
