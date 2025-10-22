
package com.constructapp.controller;

import com.constructapp.dto.MaterialDTO;
import com.constructapp.model.Material;
import com.constructapp.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/materials")
@CrossOrigin(origins = "*")
public class MaterialController {
    private final MaterialService service;
    public MaterialController(MaterialService service){ this.service = service; }

    @GetMapping
    public ResponseEntity<List<Material>> getAll(){ return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Material> getOne(@PathVariable Long id){ return ResponseEntity.ok(service.findById(id)); }

    @PostMapping
    public ResponseEntity<Material> create(@Valid @RequestBody MaterialDTO dto){
        Material created = service.create(dto);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Material> update(@PathVariable Long id, @Valid @RequestBody MaterialDTO dto){
        Material updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
