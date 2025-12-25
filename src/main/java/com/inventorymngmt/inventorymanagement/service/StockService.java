package com.inventorymngmt.inventorymanagement.service;

import com.inventorymngmt.inventorymanagement.dto.StockDTO;
import com.inventorymngmt.inventorymanagement.entity.Product;
import com.inventorymngmt.inventorymanagement.entity.Stock;
import com.inventorymngmt.inventorymanagement.entity.Warehouse;
import com.inventorymngmt.inventorymanagement.exception.ResourceNotFoundException;
import com.inventorymngmt.inventorymanagement.repository.ProductRepository;
import com.inventorymngmt.inventorymanagement.repository.StockRepository;
import com.inventorymngmt.inventorymanagement.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StockService {

    private final StockRepository stockRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;

    public List<StockDTO> getAllStocks() {
        return stockRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public StockDTO getStockById(Long id) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock", "id", id));
        return convertToDTO(stock);
    }

    public StockDTO createStock(StockDTO stockDTO) {
        Product product = productRepository.findById(stockDTO.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", stockDTO.getProductId()));

        Warehouse warehouse = warehouseRepository.findById(stockDTO.getWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", stockDTO.getWarehouseId()));

        Stock stock = convertToEntity(stockDTO, product, warehouse);
        Stock savedStock = stockRepository.save(stock);
        return convertToDTO(savedStock);
    }

    public StockDTO updateStock(Long id, StockDTO stockDTO) {
        Stock existingStock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock", "id", id));

        Product product = productRepository.findById(stockDTO.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", stockDTO.getProductId()));

        Warehouse warehouse = warehouseRepository.findById(stockDTO.getWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", stockDTO.getWarehouseId()));

        existingStock.setProduct(product);
        existingStock.setWarehouse(warehouse);
        existingStock.setQuantity(stockDTO.getQuantity());
        existingStock.setMinStockLevel(stockDTO.getMinStockLevel());

        Stock updatedStock = stockRepository.save(existingStock);
        return convertToDTO(updatedStock);
    }

    public void deleteStock(Long id) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock", "id", id));
        stockRepository.delete(stock);
    }

    public List<StockDTO> getStocksByProductId(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product", "id", productId);
        }
        return stockRepository.findByProduct_Id(productId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<StockDTO> getLowStockProducts() {
        return stockRepository.findLowStockProducts().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Long getTotalStockForProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product", "id", productId);
        }
        return stockRepository.calculateTotalStockForProduct(productId);
    }

    private StockDTO convertToDTO(Stock stock) {
        StockDTO dto = new StockDTO();
        dto.setId(stock.getId());
        dto.setProductId(stock.getProduct().getId());
        dto.setProductName(stock.getProduct().getName());
        dto.setWarehouseId(stock.getWarehouse().getId());
        dto.setWarehouseName(stock.getWarehouse().getName());
        dto.setQuantity(stock.getQuantity());
        dto.setMinStockLevel(stock.getMinStockLevel());
        return dto;
    }

    private Stock convertToEntity(StockDTO dto, Product product, Warehouse warehouse) {
        Stock stock = new Stock();
        stock.setProduct(product);
        stock.setWarehouse(warehouse);
        stock.setQuantity(dto.getQuantity());
        stock.setMinStockLevel(dto.getMinStockLevel() != null ? dto.getMinStockLevel() : 10);
        return stock;
    }
}
