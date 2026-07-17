package com.microsoft.quantum.qlmsinventoryservice.service;

import com.microsoft.quantum.qlmsinventoryservice.model.QuantumEquipment;
import com.microsoft.quantum.qlmsinventoryservice.repository.QuantumEquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private QuantumEquipmentRepository inventoryRepository;

    public List<QuantumEquipment> getAllEquipment() {
        return inventoryRepository.findAll();
    }

    public Optional<QuantumEquipment> getById(Long id) {
        return inventoryRepository.findById(id);
    }

    public QuantumEquipment addEquipment(QuantumEquipment equipment) {
        return inventoryRepository.save(equipment);
    }

    public QuantumEquipment updateStatus(Long id, String status) {
        QuantumEquipment equipment = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Equipment not found!"));
        equipment.setStatus(status);
        return inventoryRepository.save(equipment);
    }

    public void deleteEquipment(Long id) {
        inventoryRepository.deleteById(id);
    }

    public List<QuantumEquipment> getByStatus(String status) {
        return inventoryRepository.findByStatus(status);
    }
}