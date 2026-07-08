package com.microsoft.quantum.qlmsinventoryservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "quantum_equipment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuantumEquipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asset_id", unique = true, nullable = false)
    private String assetId;

    @Column(name = "serial_number")
    private String serialNumber;

    @Column(name = "equipment_type", nullable = false)
    private String equipmentType;

    @Column(nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_lab_id")
    private Lab currentLab;

    @Column(name = "calibration_due_date")
    private LocalDate calibrationDueDate;

    @Column(name = "last_calibration_date")
    private LocalDate lastCalibrationDate;

    @Column(name = "purchase_price")
    private Double purchasePrice;

    private String vendor;

    @Column(name = "special_handling")
    private String specialHandling;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}