package com.inventorymngmt.inventorymanagement.service;

import com.inventorymngmt.inventorymanagement.dto.SupplierDTO;
import com.inventorymngmt.inventorymanagement.entity.Supplier;
import com.inventorymngmt.inventorymanagement.entity.SupplierDetail;
import com.inventorymngmt.inventorymanagement.exception.ResourceNotFoundException;
import com.inventorymngmt.inventorymanagement.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public List<SupplierDTO> getAllSuppliers() {
        return supplierRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SupplierDTO getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier", "id", id));
        return convertToDTO(supplier);
    }

    public SupplierDTO createSupplier(SupplierDTO supplierDTO) {
        Supplier supplier = convertToEntity(supplierDTO);

        if (supplier.getSupplierDetail() != null) {
            supplier.getSupplierDetail().setSupplier(supplier);
        }

        Supplier savedSupplier = supplierRepository.save(supplier);
        return convertToDTO(savedSupplier);
    }

    public SupplierDTO updateSupplier(Long id, SupplierDTO supplierDTO) {
        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier", "id", id));

        existingSupplier.setName(supplierDTO.getName());
        existingSupplier.setAddress(supplierDTO.getAddress());

        if (supplierDTO.getSupplierDetail() != null) {
            if (existingSupplier.getSupplierDetail() == null) {
                SupplierDetail detail = new SupplierDetail();
                detail.setSupplier(existingSupplier);
                existingSupplier.setSupplierDetail(detail);
            }
            SupplierDetail detail = existingSupplier.getSupplierDetail();
            detail.setContactPerson(supplierDTO.getSupplierDetail().getContactPerson());
            detail.setPhoneNumber(supplierDTO.getSupplierDetail().getPhoneNumber());
            detail.setEmail(supplierDTO.getSupplierDetail().getEmail());
            detail.setWebsite(supplierDTO.getSupplierDetail().getWebsite());
            detail.setNotes(supplierDTO.getSupplierDetail().getNotes());
        }

        Supplier updatedSupplier = supplierRepository.save(existingSupplier);
        return convertToDTO(updatedSupplier);
    }

    public void deleteSupplier(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier", "id", id));
        supplierRepository.delete(supplier);
    }

    public Long countProductsBySupplier(Long supplierId) {
        if (!supplierRepository.existsById(supplierId)) {
            throw new ResourceNotFoundException("Supplier", "id", supplierId);
        }
        return supplierRepository.countProductsBySupplierId(supplierId);
    }

    private SupplierDTO convertToDTO(Supplier supplier) {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(supplier.getId());
        dto.setName(supplier.getName());
        dto.setAddress(supplier.getAddress());

        if (supplier.getSupplierDetail() != null) {
            com.inventorymngmt.inventorymanagement.dto.SupplierDetailDTO detailDTO =
                new com.inventorymngmt.inventorymanagement.dto.SupplierDetailDTO();
            detailDTO.setId(supplier.getSupplierDetail().getId());
            detailDTO.setContactPerson(supplier.getSupplierDetail().getContactPerson());
            detailDTO.setPhoneNumber(supplier.getSupplierDetail().getPhoneNumber());
            detailDTO.setEmail(supplier.getSupplierDetail().getEmail());
            detailDTO.setWebsite(supplier.getSupplierDetail().getWebsite());
            detailDTO.setNotes(supplier.getSupplierDetail().getNotes());
            dto.setSupplierDetail(detailDTO);
        }

        return dto;
    }

    private Supplier convertToEntity(SupplierDTO dto) {
        Supplier supplier = new Supplier();
        supplier.setName(dto.getName());
        supplier.setAddress(dto.getAddress());

        if (dto.getSupplierDetail() != null) {
            SupplierDetail detail = new SupplierDetail();
            detail.setContactPerson(dto.getSupplierDetail().getContactPerson());
            detail.setPhoneNumber(dto.getSupplierDetail().getPhoneNumber());
            detail.setEmail(dto.getSupplierDetail().getEmail());
            detail.setWebsite(dto.getSupplierDetail().getWebsite());
            detail.setNotes(dto.getSupplierDetail().getNotes());
            supplier.setSupplierDetail(detail);
        }

        return supplier;
    }
}
