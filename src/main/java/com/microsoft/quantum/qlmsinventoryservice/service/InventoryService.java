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
    private QuantumEquipmentRepository repository;

    public List<QuantumEquipment> getAllEquipment() {
        return repository.findAll();
    }

    public Optional<QuantumEquipment> getById(Long id) {
        return repository.findById(id);
    }

    public QuantumEquipment save(QuantumEquipment equipment) {
        return repository.save(equipment);
    }

    public List<QuantumEquipment> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<QuantumEquipment> getByLabId(Long labId) {
        return repository.findByCurrentLabId(labId);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public QuantumEquipment updateStatus(Long id, String status) {
        QuantumEquipment equipment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found!"));
        equipment.setStatus(status);
        return repository.save(equipment);
    }
}