package com.inventorymngmt.inventorymanagement.controller;

import com.inventorymngmt.inventorymanagement.dto.StockDTO;
import com.inventorymngmt.inventorymanagement.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public ResponseEntity<List<StockDTO>> getAllStocks() {
        return ResponseEntity.ok(stockService.getAllStocks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockDTO> getStockById(@PathVariable Long id) {
        return ResponseEntity.ok(stockService.getStockById(id));
    }

    @PostMapping
    public ResponseEntity<StockDTO> createStock(@Valid @RequestBody StockDTO stockDTO) {
        return new ResponseEntity<>(stockService.createStock(stockDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDTO> updateStock(@PathVariable Long id,
                                                @Valid @RequestBody StockDTO stockDTO) {
        return ResponseEntity.ok(stockService.updateStock(id, stockDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable Long id) {
        stockService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<StockDTO>> getStocksByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(stockService.getStocksByProductId(productId));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<StockDTO>> getLowStockProducts() {
        return ResponseEntity.ok(stockService.getLowStockProducts());
    }

    @GetMapping("/product/{productId}/total")
    public ResponseEntity<Long> getTotalStockForProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(stockService.getTotalStockForProduct(productId));
    }
}
