package com.inventorymngmt.inventorymanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDetailDTO {
    private Long id;

    @NotEmpty(message = "Contact person is required")
    private String contactPerson;

    @NotEmpty(message = "Phone number is required")
    private String phoneNumber;

    @Email(message = "Invalid email format")
    @NotEmpty(message = "Email is required")
    private String email;

    private String website;
    private String notes;
}
