package com.fst.marketPlace.controller;

import com.fst.marketPlace.entity.Car;
import com.fst.marketPlace.service.CarService;
import com.fst.marketPlace.service.CompareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
@RequestMapping("/compare")
public class CompareController {
    
    @Autowired
    private CompareService compareService;
    
    @Autowired
    private CarService carService;
    
    @GetMapping
    public String showComparePage(Model model) {
        // Récupérer tous les véhicules disponibles pour la sélection
        model.addAttribute("allCars", carService.getAllAvailableCars());
        return "compare";
    }
    
    @GetMapping("/result")
    public String compareResult(@RequestParam(required = false) Long car1,
                                @RequestParam(required = false) Long car2,
                                Model model) {
        model.addAttribute("allCars", carService.getAllAvailableCars());
        
        if (car1 != null && car2 != null) {
            Car vehicle1 = carService.getCarById(car1);
            Car vehicle2 = carService.getCarById(car2);
            model.addAttribute("car1", vehicle1);
            model.addAttribute("car2", vehicle2);
        }
        
        return "compare";
    }
    
    @PostMapping("/add/{id}")
    public String addToCompare(@PathVariable Long id,
                              @RequestParam(required = false) String redirectUrl) {
        compareService.addToCompare(id);
        return "redirect:" + (redirectUrl != null ? redirectUrl : "/compare");
    }
    
    @GetMapping("/remove/{id}")
    public String removeFromCompare(@PathVariable Long id) {
        compareService.removeFromCompare(id);
        return "redirect:/compare";
    }
    
    @GetMapping("/clear")
    public String clearCompare() {
        compareService.clearCompare();
        return "redirect:/compare";
    }
}