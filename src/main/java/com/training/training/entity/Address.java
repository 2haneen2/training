package com.training.training.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "address")
@Getter
@Setter
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String label;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String city;


    @Column(nullable = false)
    private String street;

    @Column(name = "building_number")
    private String buildingNumber;

    private String floor;

    @Column(name = "apartment_number")
    private String apartmentNumber;

    private Double latitude;
    private Double longitude;

    @Column(name = "delivery_notes")
    private String deliveryNotes;

    @Column(name = "is_default", nullable = false)
    private boolean defaultAddress = false;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at", insertable = false, updatable = false)
    private LocalDateTime deletedAt;
}