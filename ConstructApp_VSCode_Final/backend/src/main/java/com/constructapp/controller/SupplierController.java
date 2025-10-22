
package com.constructapp.controller;
import com.constructapp.model.Supplier;
import com.constructapp.service.SupplierService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin(origins = "*")
public class SupplierController {
    private final SupplierService service;
    public SupplierController(SupplierService service){ this.service = service; }
    @GetMapping public ResponseEntity<List<Supplier>> getAll(){ return ResponseEntity.ok(service.findAll()); }
    @GetMapping("/{id}") public ResponseEntity<Supplier> getOne(@PathVariable Long id){ return ResponseEntity.ok(service.findById(id)); }
    @PostMapping public ResponseEntity<Supplier> create(@RequestBody Supplier s){ return ResponseEntity.status(201).body(service.create(s)); }
    @PutMapping("/{id}") public ResponseEntity<Supplier> update(@PathVariable Long id, @RequestBody Supplier s){ return ResponseEntity.ok(service.update(id,s)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
