package com.fst.marketPlace.dto;

import com.fst.marketPlace.entity.FuelType;
import com.fst.marketPlace.entity.Transmission;

public class CarDTO {
    
    private String brand;
    private String model;
    private Integer year;
    private Integer mileage;
    private Double price;
    private String description;
    private FuelType fuelType;
    private Transmission transmission;
    private String imageUrl;  // ← AJOUTÉ
    
    // Getters et Setters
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
    
    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
    
    public Transmission getTransmission() { return transmission; }
    public void setTransmission(Transmission transmission) { this.transmission = transmission; }
    
    // ← AJOUTÉ
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}