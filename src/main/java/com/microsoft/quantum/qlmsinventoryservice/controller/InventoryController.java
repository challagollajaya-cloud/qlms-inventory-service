package com.microsoft.quantum.qlmsinventoryservice.controller;

import com.microsoft.quantum.qlmsinventoryservice.model.QuantumEquipment;
import com.microsoft.quantum.qlmsinventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/equipment")
    public List<QuantumEquipment> getAllEquipment() {
        return inventoryService.getAllEquipment();
    }

    @GetMapping("/equipment/{id}")
    public ResponseEntity<QuantumEquipment> getById(@PathVariable Long id) {
        return inventoryService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/equipment")
    public QuantumEquipment addEquipment(@RequestBody QuantumEquipment equipment) {
        return inventoryService.save(equipment);
    }

    @PutMapping("/equipment/{id}")
    public QuantumEquipment updateEquipment(
            @PathVariable Long id,
            @RequestBody QuantumEquipment equipment) {
        equipment.setId(id);
        return inventoryService.save(equipment);
    }

    @PutMapping("/equipment/{id}/status")
    public QuantumEquipment updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return inventoryService.updateStatus(id, status);
    }

    @DeleteMapping("/equipment/{id}")
    public ResponseEntity<Void> deleteEquipment(@PathVariable Long id) {
        inventoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/equipment/status/{status}")
    public List<QuantumEquipment> getByStatus(@PathVariable String status) {
        return inventoryService.getByStatus(status);
    }
}