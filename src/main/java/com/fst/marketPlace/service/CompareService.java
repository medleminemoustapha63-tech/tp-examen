package com.fst.marketPlace.service;

import com.fst.marketPlace.entity.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;
import java.util.stream.Collectors;

@Service
@SessionScope
public class CompareService {
    
    @Autowired
    private CarService carService;
    
    private final Set<Long> compareList = new LinkedHashSet<>();
    
    public void addToCompare(Long carId) {
        if (compareList.size() < 4) {
            compareList.add(carId);
        }
    }
    
    public void removeFromCompare(Long carId) {
        compareList.remove(carId);
    }
    
    public void clearCompare() {
        compareList.clear();
    }
    
    public List<Car> getCarsForComparison(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            ids = new ArrayList<>(compareList);
        }
        return ids.stream()
                .map(carService::getCarById)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
    
    public Map<String, List<Object>> getComparisonSpecs(List<Long> ids) {
        List<Car> cars = getCarsForComparison(ids);
        Map<String, List<Object>> specs = new LinkedHashMap<>();
        
        specs.put("Marque", cars.stream().map(Car::getBrand).collect(Collectors.toList()));
        specs.put("Modèle", cars.stream().map(Car::getModel).collect(Collectors.toList()));
        specs.put("Année", cars.stream().map(Car::getYear).collect(Collectors.toList()));
        specs.put("Kilométrage", cars.stream().map(Car::getMileage).collect(Collectors.toList()));
        specs.put("Prix", cars.stream().map(Car::getPrice).collect(Collectors.toList()));
        specs.put("Carburant", cars.stream().map(Car::getFuelType).collect(Collectors.toList()));
        specs.put("Transmission", cars.stream().map(Car::getTransmission).collect(Collectors.toList()));
        
        return specs;
    }
}