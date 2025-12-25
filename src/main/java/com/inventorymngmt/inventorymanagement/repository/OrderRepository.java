package com.inventorymngmt.inventorymanagement.repository;

import com.inventorymngmt.inventorymanagement.entity.Order;
import com.inventorymngmt.inventorymanagement.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Query 6: Find all orders that contain a specific product
    @Query("SELECT DISTINCT o FROM Order o JOIN o.orderItems oi " +
           "WHERE oi.product.id = :productId")
    List<Order> findOrdersByProductId(@Param("productId") Long productId);

    // Query 3: Find all products associated with a specific order (via custom query)
    @Query("SELECT oi.product FROM OrderItem oi WHERE oi.order.id = :orderId")
    List<com.inventorymngmt.inventorymanagement.entity.Product> findProductsByOrderId(@Param("orderId") Long orderId);

    // Helper: Find orders by status
    List<Order> findByStatus(OrderStatus status);

    // Helper: Find orders by customer name
    List<Order> findByCustomerNameContainingIgnoreCase(String customerName);
}
