
package com.constructapp.service;
import com.constructapp.model.Supplier;
import com.constructapp.exception.ResourceNotFoundException;
import com.constructapp.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepo;
    public SupplierService(SupplierRepository supplierRepo){ this.supplierRepo = supplierRepo; }
    public List<Supplier> findAll(){ return supplierRepo.findAll(); }
    public Supplier findById(Long id){ return supplierRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier no encontrado")); }
    public Supplier create(Supplier s){ return supplierRepo.save(s); }
    public Supplier update(Long id, Supplier s){ Supplier existing = findById(id); existing.setName(s.getName()); existing.setContact(s.getContact()); return supplierRepo.save(existing); }
    public void delete(Long id){ Supplier existing = findById(id); supplierRepo.delete(existing); }
}
