package com.fst.marketPlace.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cars")
public class Car {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String brand;
    private String model;
    private Integer year;
    private Integer mileage;
    private Double price;
    
    @Column(length = 1000)
    private String description;
    
    private String imageUrl;
    
    @Enumerated(EnumType.STRING)
    private FuelType fuelType;
    
    @Enumerated(EnumType.STRING)
    private Transmission transmission;
    
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;
    
    private boolean available = true;
    
    @Enumerated(EnumType.STRING)
    private CarStatus status = CarStatus.PENDING;  // ← NOUVEAU
    
    @Column(name = "rejection_reason")
    private String rejectionReason;  // Motif du rejet
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "validated_at")
    private LocalDateTime validatedAt;  // Date de validation/rejet
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
    
    public Transmission getTransmission() { return transmission; }
    public void setTransmission(Transmission transmission) { this.transmission = transmission; }
    
    public User getSeller() { return seller; }
    public void setSeller(User seller) { this.seller = seller; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    public CarStatus getStatus() { return status; }
    public void setStatus(CarStatus status) { 
        this.status = status;
        this.validatedAt = LocalDateTime.now();
    }
    
    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getValidatedAt() { return validatedAt; }
    public void setValidatedAt(LocalDateTime validatedAt) { this.validatedAt = validatedAt; }
    
    // Méthodes utilitaires
    public boolean isApproved() {
        return status == CarStatus.APPROVED;
    }
    
    public boolean isPending() {
        return status == CarStatus.PENDING;
    }
    
    public boolean isRejected() {
        return status == CarStatus.REJECTED;
    }
}