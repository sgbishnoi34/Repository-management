package com.inventorymngmt.inventorymanagement.dto;

import com.inventorymngmt.inventorymanagement.entity.OrderStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;

    @NotEmpty(message = "Order number is required")
    private String orderNumber;

    private LocalDateTime orderDate;

    @NotEmpty(message = "Customer name is required")
    private String customerName;

    @NotNull(message = "Order status is required")
    private OrderStatus status;

    private BigDecimal totalAmount;

    @Valid
    private List<OrderItemDTO> orderItems = new ArrayList<>();
}
