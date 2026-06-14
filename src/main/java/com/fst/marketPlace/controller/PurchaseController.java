package com.fst.marketPlace.controller;

import com.fst.marketPlace.entity.Car;
import com.fst.marketPlace.entity.User;
import com.fst.marketPlace.service.CarService;
import com.fst.marketPlace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    private CarService carService;

    @Autowired
    private UserService userService;

    @PostMapping("/buy/{id}")
    public String buyCar(@PathVariable Long id, 
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        
        Car car = carService.getCarById(id);
        
        if (car == null) {
            redirectAttributes.addFlashAttribute("error", "Véhicule non trouvé !");
            return "redirect:/cars/list";
        }
        
        if (!car.isAvailable()) {
            redirectAttributes.addFlashAttribute("error", "Ce véhicule n'est plus disponible !");
            return "redirect:/cars/list";
        }
        
        if (authentication == null) {
            redirectAttributes.addFlashAttribute("error", "Veuillez vous connecter pour acheter !");
            return "redirect:/login";
        }
        
        User buyer = userService.findByUsername(authentication.getName());
        
        car.setAvailable(false);
        carService.updateCarAvailability(id, false);
        
        redirectAttributes.addFlashAttribute("success", 
            "Félicitations ! Vous avez acheté " + car.getBrand() + " " + car.getModel());
        
        return "redirect:/purchase/confirmation/" + id;
    }
    
    @GetMapping("/confirmation/{id}")
    public String confirmation(@PathVariable Long id, Model model) {
        model.addAttribute("car", carService.getCarById(id));
        return "purchase/confirmation";
    }
}