package com.inventorymngmt.inventorymanagement.service;

import com.inventorymngmt.inventorymanagement.dto.WarehouseDTO;
import com.inventorymngmt.inventorymanagement.entity.Warehouse;
import com.inventorymngmt.inventorymanagement.exception.ResourceNotFoundException;
import com.inventorymngmt.inventorymanagement.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public List<WarehouseDTO> getAllWarehouses() {
        return warehouseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WarehouseDTO getWarehouseById(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", id));
        return convertToDTO(warehouse);
    }

    public WarehouseDTO createWarehouse(WarehouseDTO warehouseDTO) {
        Warehouse warehouse = convertToEntity(warehouseDTO);
        Warehouse savedWarehouse = warehouseRepository.save(warehouse);
        return convertToDTO(savedWarehouse);
    }

    public WarehouseDTO updateWarehouse(Long id, WarehouseDTO warehouseDTO) {
        Warehouse existingWarehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", id));

        existingWarehouse.setName(warehouseDTO.getName());
        existingWarehouse.setCode(warehouseDTO.getCode());
        existingWarehouse.setAddress(warehouseDTO.getAddress());

        Warehouse updatedWarehouse = warehouseRepository.save(existingWarehouse);
        return convertToDTO(updatedWarehouse);
    }

    public void deleteWarehouse(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", id));
        warehouseRepository.delete(warehouse);
    }

    public List<WarehouseDTO> getWarehousesWithProductInStock(Long productId) {
        return warehouseRepository.findWarehousesWithProductInStock(productId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private WarehouseDTO convertToDTO(Warehouse warehouse) {
        WarehouseDTO dto = new WarehouseDTO();
        dto.setId(warehouse.getId());
        dto.setName(warehouse.getName());
        dto.setCode(warehouse.getCode());
        dto.setAddress(warehouse.getAddress());
        return dto;
    }

    private Warehouse convertToEntity(WarehouseDTO dto) {
        Warehouse warehouse = new Warehouse();
        warehouse.setName(dto.getName());
        warehouse.setCode(dto.getCode());
        warehouse.setAddress(dto.getAddress());
        return warehouse;
    }
}
