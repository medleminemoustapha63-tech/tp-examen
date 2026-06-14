package com.fst.marketPlace.repository;

import com.fst.marketPlace.entity.Car;
import com.fst.marketPlace.entity.CarStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    
    // Pour les acheteurs (uniquement approuvées)
    List<Car> findByStatusAndAvailableTrueOrderByCreatedAtDesc(CarStatus status);
    List<Car> findTop6ByStatusAndAvailableTrueOrderByCreatedAtDesc(CarStatus status);
    List<Car> findByBrandContainingIgnoreCaseAndStatusAndAvailableTrue(String brand, CarStatus status);
    
    // Pour les vendeurs
    List<Car> findBySellerIdOrderByCreatedAtDesc(Long sellerId);
    
    // Pour l'admin
    List<Car> findAllByOrderByCreatedAtDesc();
    List<Car> findByStatusOrderByCreatedAtDesc(CarStatus status);
    long countByStatus(CarStatus status);
}