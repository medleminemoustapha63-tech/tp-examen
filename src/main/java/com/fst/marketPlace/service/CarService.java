package com.fst.marketPlace.service;

import com.fst.marketPlace.dto.CarDTO;
import com.fst.marketPlace.entity.Car;
import com.fst.marketPlace.entity.CarStatus;
import com.fst.marketPlace.entity.User;
import com.fst.marketPlace.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CarService {
    
    @Autowired
    private CarRepository carRepository;
    
    // Pour les acheteurs
    public List<Car> getAllAvailableCars() {
        return carRepository.findByStatusAndAvailableTrueOrderByCreatedAtDesc(CarStatus.APPROVED);
    }
    
    public List<Car> getRecentCars(int limit) {
        return carRepository.findTop6ByStatusAndAvailableTrueOrderByCreatedAtDesc(CarStatus.APPROVED);
    }
    
    public List<Car> getCarsBySeller(Long sellerId) {
        return carRepository.findBySellerIdOrderByCreatedAtDesc(sellerId);
    }
    
    public Car getCarById(Long id) {
        return carRepository.findById(id).orElse(null);
    }
    
    public List<Car> searchByBrand(String brand) {
        return carRepository.findByBrandContainingIgnoreCaseAndStatusAndAvailableTrue(brand, CarStatus.APPROVED);
    }
    
    // Pour l'admin
    public List<Car> getPendingCars() {
        return carRepository.findByStatusOrderByCreatedAtDesc(CarStatus.PENDING);
    }
    
    public List<Car> getApprovedCars() {
        return carRepository.findByStatusOrderByCreatedAtDesc(CarStatus.APPROVED);
    }
    
    public List<Car> getRejectedCars() {
        return carRepository.findByStatusOrderByCreatedAtDesc(CarStatus.REJECTED);
    }
    
    public List<Car> getAllCars() {
        return carRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public long countPendingCars() {
        return carRepository.countByStatus(CarStatus.PENDING);
    }
    
    public long countApprovedCars() {
        return carRepository.countByStatus(CarStatus.APPROVED);
    }
    
    public long countRejectedCars() {
        return carRepository.countByStatus(CarStatus.REJECTED);
    }
    
    @Transactional
    public Car createCar(CarDTO carDTO, User seller) {
        Car car = new Car();
        car.setBrand(carDTO.getBrand());
        car.setModel(carDTO.getModel());
        car.setYear(carDTO.getYear());
        car.setMileage(carDTO.getMileage());
        car.setPrice(carDTO.getPrice());
        car.setDescription(carDTO.getDescription());
        car.setFuelType(carDTO.getFuelType());
        car.setTransmission(carDTO.getTransmission());
        car.setImageUrl(carDTO.getImageUrl());
        car.setSeller(seller);
        car.setAvailable(true);
        car.setStatus(CarStatus.PENDING);
        return carRepository.save(car);
    }
    
    @Transactional
    public Car updateCar(Long id, CarDTO carDTO) {
        Car car = getCarById(id);
        if (car != null) {
            car.setBrand(carDTO.getBrand());
            car.setModel(carDTO.getModel());
            car.setYear(carDTO.getYear());
            car.setMileage(carDTO.getMileage());
            car.setPrice(carDTO.getPrice());
            car.setDescription(carDTO.getDescription());
            car.setFuelType(carDTO.getFuelType());
            car.setTransmission(carDTO.getTransmission());
            car.setImageUrl(carDTO.getImageUrl());
            car.setStatus(CarStatus.PENDING);  // Remis en attente
            return carRepository.save(car);
        }
        return null;
    }
    
    @Transactional
    public void approveCar(Long id) {
        Car car = getCarById(id);
        if (car != null) {
            car.setStatus(CarStatus.APPROVED);
            carRepository.save(car);
        }
    }
    
    @Transactional
    public void rejectCar(Long id, String reason) {
        Car car = getCarById(id);
        if (car != null) {
            car.setStatus(CarStatus.REJECTED);
            car.setRejectionReason(reason);
            carRepository.save(car);
        }
    }
    
    @Transactional
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
    
    public long countAllCars() {
        return carRepository.count();
    }
    
    @Transactional
    public void updateCarAvailability(Long id, boolean available) {
        Car car = getCarById(id);
        if (car != null) {
            car.setAvailable(available);
            carRepository.save(car);
        }
    }
}