package com.inventorymngmt.inventorymanagement.config;

import com.inventorymngmt.inventorymanagement.entity.*;
import com.inventorymngmt.inventorymanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    @Profile("dev")
    CommandLineRunner initDatabase(
            SupplierRepository supplierRepository,
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository,
            StockRepository stockRepository,
            OrderRepository orderRepository) {

        return args -> {
            // Create Suppliers with OneToOne SupplierDetail
            SupplierDetail detail1 = new SupplierDetail();
            detail1.setContactPerson("John Smith");
            detail1.setPhoneNumber("+1-555-0101");
            detail1.setEmail("john@techsupplies.com");
            detail1.setWebsite("www.techsupplies.com");
            detail1.setNotes("Premium electronics supplier");

            Address address1 = new Address("123 Tech Street", "San Francisco", "CA", "94105", "USA");

            Supplier supplier1 = new Supplier();
            supplier1.setName("Tech Supplies Co.");
            supplier1.setAddress(address1);
            supplier1.setSupplierDetail(detail1);
            detail1.setSupplier(supplier1);

            SupplierDetail detail2 = new SupplierDetail();
            detail2.setContactPerson("Sarah Johnson");
            detail2.setPhoneNumber("+1-555-0202");
            detail2.setEmail("sarah@officepro.com");
            detail2.setWebsite("www.officepro.com");
            detail2.setNotes("Office supplies specialist");

            Address address2 = new Address("456 Business Ave", "New York", "NY", "10001", "USA");

            Supplier supplier2 = new Supplier();
            supplier2.setName("Office Pro Inc.");
            supplier2.setAddress(address2);
            supplier2.setSupplierDetail(detail2);
            detail2.setSupplier(supplier2);

            supplierRepository.saveAll(Arrays.asList(supplier1, supplier2));

            // Create Products (ManyToOne with Supplier)
            Product laptop = new Product();
            laptop.setName("Dell Laptop XPS 15");
            laptop.setDescription("High-performance laptop with 16GB RAM");
            laptop.setPrice(new BigDecimal("1299.99"));
            laptop.setSku("LAPTOP-XPS15");
            laptop.setSupplier(supplier1);

            Product mouse = new Product();
            mouse.setName("Wireless Mouse");
            mouse.setDescription("Ergonomic wireless mouse");
            mouse.setPrice(new BigDecimal("29.99"));
            mouse.setSku("MOUSE-WL01");
            mouse.setSupplier(supplier1);

            Product desk = new Product();
            desk.setName("Standing Desk");
            desk.setDescription("Adjustable height standing desk");
            desk.setPrice(new BigDecimal("499.99"));
            desk.setSku("DESK-STD01");
            desk.setSupplier(supplier2);

            Product chair = new Product();
            chair.setName("Office Chair");
            chair.setDescription("Ergonomic office chair with lumbar support");
            chair.setPrice(new BigDecimal("299.99"));
            chair.setSku("CHAIR-ERG01");
            chair.setSupplier(supplier2);

            Product monitor = new Product();
            monitor.setName("4K Monitor");
            monitor.setDescription("27-inch 4K UHD monitor");
            monitor.setPrice(new BigDecimal("399.99"));
            monitor.setSku("MON-4K27");
            monitor.setSupplier(supplier1);

            productRepository.saveAll(Arrays.asList(laptop, mouse, desk, chair, monitor));

            // Create Warehouses
            Address warehouseAddress1 = new Address("789 Warehouse Rd", "Los Angeles", "CA", "90001", "USA");
            Warehouse warehouse1 = new Warehouse();
            warehouse1.setName("West Coast Warehouse");
            warehouse1.setCode("WH-WEST-01");
            warehouse1.setAddress(warehouseAddress1);

            Address warehouseAddress2 = new Address("321 Storage Blvd", "Chicago", "IL", "60601", "USA");
            Warehouse warehouse2 = new Warehouse();
            warehouse2.setName("Central Warehouse");
            warehouse2.setCode("WH-CENT-01");
            warehouse2.setAddress(warehouseAddress2);

            Address warehouseAddress3 = new Address("654 Depot Lane", "Boston", "MA", "02101", "USA");
            Warehouse warehouse3 = new Warehouse();
            warehouse3.setName("East Coast Warehouse");
            warehouse3.setCode("WH-EAST-01");
            warehouse3.setAddress(warehouseAddress3);

            warehouseRepository.saveAll(Arrays.asList(warehouse1, warehouse2, warehouse3));

            // Create Stock (ManyToOne relationships)
            Stock stock1 = new Stock(null, laptop, warehouse1, 15, 5);
            Stock stock2 = new Stock(null, laptop, warehouse2, 20, 5);
            Stock stock3 = new Stock(null, mouse, warehouse1, 100, 20);
            Stock stock4 = new Stock(null, mouse, warehouse3, 75, 20);
            Stock stock5 = new Stock(null, desk, warehouse2, 8, 3);
            Stock stock6 = new Stock(null, chair, warehouse1, 25, 10);
            Stock stock7 = new Stock(null, chair, warehouse3, 2, 10); // Low stock
            Stock stock8 = new Stock(null, monitor, warehouse1, 30, 10);
            Stock stock9 = new Stock(null, monitor, warehouse2, 25, 10);

            stockRepository.saveAll(Arrays.asList(stock1, stock2, stock3, stock4, stock5, stock6, stock7, stock8, stock9));

            // Create Orders (ManyToMany with Products via OrderItem)
            Order order1 = new Order();
            order1.setOrderNumber("ORD-2024-001");
            order1.setOrderDate(LocalDateTime.now().minusDays(5));
            order1.setCustomerName("ABC Corporation");
            order1.setStatus(OrderStatus.DELIVERED);

            OrderItem item1 = new OrderItem();
            item1.setOrder(order1);
            item1.setProduct(laptop);
            item1.setQuantity(5);
            item1.setUnitPrice(laptop.getPrice());
            item1.calculateSubtotal();

            OrderItem item2 = new OrderItem();
            item2.setOrder(order1);
            item2.setProduct(mouse);
            item2.setQuantity(10);
            item2.setUnitPrice(mouse.getPrice());
            item2.calculateSubtotal();

            order1.getOrderItems().addAll(Arrays.asList(item1, item2));
            order1.setTotalAmount(item1.getSubtotal().add(item2.getSubtotal()));

            Order order2 = new Order();
            order2.setOrderNumber("ORD-2024-002");
            order2.setOrderDate(LocalDateTime.now().minusDays(2));
            order2.setCustomerName("XYZ Enterprises");
            order2.setStatus(OrderStatus.PROCESSING);

            OrderItem item3 = new OrderItem();
            item3.setOrder(order2);
            item3.setProduct(desk);
            item3.setQuantity(3);
            item3.setUnitPrice(desk.getPrice());
            item3.calculateSubtotal();

            OrderItem item4 = new OrderItem();
            item4.setOrder(order2);
            item4.setProduct(chair);
            item4.setQuantity(3);
            item4.setUnitPrice(chair.getPrice());
            item4.calculateSubtotal();

            order2.getOrderItems().addAll(Arrays.asList(item3, item4));
            order2.setTotalAmount(item3.getSubtotal().add(item4.getSubtotal()));

            Order order3 = new Order();
            order3.setOrderNumber("ORD-2024-003");
            order3.setOrderDate(LocalDateTime.now());
            order3.setCustomerName("Tech Startup Inc");
            order3.setStatus(OrderStatus.PENDING);

            OrderItem item5 = new OrderItem();
            item5.setOrder(order3);
            item5.setProduct(laptop);
            item5.setQuantity(10);
            item5.setUnitPrice(laptop.getPrice());
            item5.calculateSubtotal();

            OrderItem item6 = new OrderItem();
            item6.setOrder(order3);
            item6.setProduct(monitor);
            item6.setQuantity(10);
            item6.setUnitPrice(monitor.getPrice());
            item6.calculateSubtotal();

            order3.getOrderItems().addAll(Arrays.asList(item5, item6));
            order3.setTotalAmount(item5.getSubtotal().add(item6.getSubtotal()));

            orderRepository.saveAll(Arrays.asList(order1, order2, order3));

            System.out.println("✓ Sample data initialized successfully!");
            System.out.println("✓ Created " + supplierRepository.count() + " suppliers");
            System.out.println("✓ Created " + productRepository.count() + " products");
            System.out.println("✓ Created " + warehouseRepository.count() + " warehouses");
            System.out.println("✓ Created " + stockRepository.count() + " stock entries");
            System.out.println("✓ Created " + orderRepository.count() + " orders");
        };
    }
}
