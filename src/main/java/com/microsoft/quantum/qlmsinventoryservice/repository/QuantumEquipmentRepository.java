package com.microsoft.quantum.qlmsinventoryservice.repository;

import com.microsoft.quantum.qlmsinventoryservice.model.QuantumEquipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface QuantumEquipmentRepository
        extends JpaRepository<QuantumEquipment, Long> {

    List<QuantumEquipment> findByStatus(String status);
    List<QuantumEquipment> findByCurrentLabId(Long labId);
    List<QuantumEquipment> findByEquipmentType(String type);
    List<QuantumEquipment> findByCalibrationDueDateBefore(LocalDate date);
    boolean existsByAssetId(String assetId);
}