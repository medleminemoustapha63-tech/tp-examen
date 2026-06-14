package com.fst.marketPlace.controller;

import com.fst.marketPlace.service.CarService;
import com.fst.marketPlace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private CarService carService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Statistiques
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalCars", carService.countAllCars());
        model.addAttribute("pendingCount", carService.countPendingCars());
        model.addAttribute("approvedCount", carService.countApprovedCars());
        model.addAttribute("rejectedCount", carService.countRejectedCars());
        
        // Listes par statut
        model.addAttribute("pendingCars", carService.getPendingCars());
        model.addAttribute("approvedCars", carService.getApprovedCars());
        model.addAttribute("rejectedCars", carService.getRejectedCars());
        
        return "admin/dashboard";
    }
    
    @PostMapping("/approve-car/{id}")
    public String approveCar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        carService.approveCar(id);
        redirectAttributes.addFlashAttribute("success", "Annonce approuvée avec succès !");
        return "redirect:/admin/dashboard";
    }
    
    @PostMapping("/reject-car/{id}")
    public String rejectCar(@PathVariable Long id, 
                            @RequestParam(required = false) String reason,
                            RedirectAttributes redirectAttributes) {
        String rejectionReason = (reason != null && !reason.isEmpty()) ? reason : "Non conforme aux règles";
        carService.rejectCar(id, rejectionReason);
        redirectAttributes.addFlashAttribute("success", "Annonce rejetée !");
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }
    
    @PostMapping("/users/{id}/disable")
    public String disableUser(@PathVariable Long id) {
        userService.disableUser(id);
        return "redirect:/admin/users";
    }
    
    @PostMapping("/users/{id}/enable")
    public String enableUser(@PathVariable Long id) {
        userService.enableUser(id);
        return "redirect:/admin/users";
    }
    
    @PostMapping("/users/{id}/role/{roleName}")
    public String changeUserRole(@PathVariable Long id, @PathVariable String roleName) {
        userService.changeUserRole(id, roleName);
        return "redirect:/admin/users";
    }
}