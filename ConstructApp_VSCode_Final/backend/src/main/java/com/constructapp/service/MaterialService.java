
package com.constructapp.service;

import com.constructapp.dto.MaterialDTO;
import com.constructapp.exception.ResourceNotFoundException;
import com.constructapp.model.Material;
import com.constructapp.model.Supplier;
import com.constructapp.repository.MaterialRepository;
import com.constructapp.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class MaterialService {
    private final MaterialRepository materialRepo;
    private final SupplierRepository supplierRepo;

    public MaterialService(MaterialRepository materialRepo, SupplierRepository supplierRepo) {
        this.materialRepo = materialRepo;
        this.supplierRepo = supplierRepo;
    }

    public List<Material> findAll() { return materialRepo.findAll(); }

    public Material findById(Long id) {
        return materialRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Material no encontrado con id " + id));
    }

    public Material create(MaterialDTO dto) {
        Supplier supplier = supplierRepo.findById(dto.getSupplierId())
            .orElseThrow(() -> new ResourceNotFoundException("Supplier no encontrado"));
        Material m = new Material();
        m.setName(dto.getName());
        m.setDescription(dto.getDescription());
        m.setPrice(dto.getPrice());
        m.setQuantity(dto.getQuantity());
        m.setSupplier(supplier);
        return materialRepo.save(m);
    }

    public Material update(Long id, MaterialDTO dto) {
        Material existing = findById(id);
        Supplier supplier = supplierRepo.findById(dto.getSupplierId())
            .orElseThrow(() -> new ResourceNotFoundException("Supplier no encontrado"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        existing.setSupplier(supplier);
        return materialRepo.save(existing);
    }

    public void delete(Long id) {
        Material existing = findById(id);
        materialRepo.delete(existing);
    }
}
