package com.fst.marketPlace.entity;

public enum CarStatus {
    PENDING("⏳ En attente", "warning"),
    APPROVED("✅ Approuvé", "success"),
    REJECTED("❌ Rejeté", "danger");
    
    private final String label;
    private final String color;
    
    CarStatus(String label, String color) {
        this.label = label;
        this.color = color;
    }
    
    public String getLabel() { return label; }
    public String getColor() { return color; }
}