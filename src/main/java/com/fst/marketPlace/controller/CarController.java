package com.fst.marketPlace.controller;

import com.fst.marketPlace.dto.CarDTO;
import com.fst.marketPlace.entity.Car;
import com.fst.marketPlace.entity.User;
import com.fst.marketPlace.service.CarService;
import com.fst.marketPlace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cars")
public class CarController {
    
    @Autowired
    private CarService carService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/list")
    public String listCars(@RequestParam(required = false) String brand,
                          @RequestParam(required = false) String fuelType,
                          Model model) {
        if (brand != null && !brand.isEmpty()) {
            model.addAttribute("cars", carService.searchByBrand(brand));
        } else {
            model.addAttribute("cars", carService.getAllAvailableCars());
        }
        return "cars/list";
    }
    
    @GetMapping("/details/{id}")
    public String carDetails(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        if (car == null) {
            return "redirect:/cars/list";
        }
        model.addAttribute("car", car);
        return "cars/details";
    }
    
    @GetMapping("/add")
    @PreAuthorize("hasRole('VENDEUR')")
    public String showAddForm(Model model) {
        model.addAttribute("carDTO", new CarDTO());
        return "cars/add";
    }
    
    @PostMapping("/add")
    @PreAuthorize("hasRole('VENDEUR')")
    public String addCar(@ModelAttribute CarDTO carDTO,
                        Authentication authentication,
                        RedirectAttributes redirectAttributes) {
        User seller = userService.findByUsername(authentication.getName());
        Car car = carService.createCar(carDTO, seller);
        redirectAttributes.addFlashAttribute("success", "Annonce ajoutée avec succès !");
        return "redirect:/cars/details/" + car.getId();
    }
    
    @GetMapping("/my-ads")
    @PreAuthorize("hasRole('VENDEUR')")
    public String myListings(Authentication authentication, Model model) {
        User seller = userService.findByUsername(authentication.getName());
        model.addAttribute("cars", carService.getCarsBySeller(seller.getId()));
        return "cars/my-ads";
    }
    
    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('VENDEUR')")
    public String showEditForm(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        model.addAttribute("car", car);
        return "cars/edit";
    }
    
    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('VENDEUR')")
    public String editCar(@PathVariable Long id,
                         @ModelAttribute CarDTO carDTO,
                         RedirectAttributes redirectAttributes) {
        carService.updateCar(id, carDTO);
        redirectAttributes.addFlashAttribute("success", "Annonce modifiée avec succès !");
        return "redirect:/cars/details/" + id;
    }
    
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('VENDEUR')")
    public String deleteCar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        carService.deleteCar(id);
        redirectAttributes.addFlashAttribute("success", "Annonce supprimée avec succès !");
        return "redirect:/cars/my-ads";
    }
}