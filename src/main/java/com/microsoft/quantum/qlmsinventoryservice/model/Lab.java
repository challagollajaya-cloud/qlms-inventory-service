package com.microsoft.quantum.qlmsinventoryservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "labs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String location;
    private String country;
    private String city;
    private String building;
    private String floor;
    private String room;

    @Column(name = "lab_manager_email")
    private String labManagerEmail;

    @Builder.Default
    private Boolean active = true;
}