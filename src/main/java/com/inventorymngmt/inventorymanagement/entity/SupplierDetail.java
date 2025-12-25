package com.inventorymngmt.inventorymanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "supplier_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Contact person is required")
    private String contactPerson;

    @NotEmpty(message = "Phone number is required")
    private String phoneNumber;

    @Email(message = "Invalid email format")
    @NotEmpty(message = "Email is required")
    private String email;

    private String website;

    @Column(length = 1000)
    private String notes;

    @OneToOne(mappedBy = "supplierDetail")
    private Supplier supplier;
}
