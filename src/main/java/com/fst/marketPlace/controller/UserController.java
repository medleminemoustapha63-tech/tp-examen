package com.fst.marketPlace.controller;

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
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private CarService carService;
    
    @GetMapping("/profile")
    public String showProfile(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("user", user);
        model.addAttribute("annoncesCount", carService.getCarsBySeller(user.getId()).size());
        return "user/profile";
    }
    
    // ✅ AJOUTER CETTE MÉTHODE
    @GetMapping("/profile/edit")
    public String showEditForm(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("user", user);
        return "user/edit-profile";
    }
    
    @PostMapping("/profile/update")
    public String updateProfile(Authentication authentication,
                               @RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String phoneNumber,
                               RedirectAttributes redirectAttributes) {
        User user = userService.findByUsername(authentication.getName());
        userService.updateProfile(user.getId(), firstName, lastName, phoneNumber);
        redirectAttributes.addFlashAttribute("success", "Profil mis à jour avec succès !");
        return "redirect:/user/profile";
    }
    
    @PostMapping("/profile/change-password")
    public String changePassword(Authentication authentication,
                                @RequestParam String currentPassword,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                RedirectAttributes redirectAttributes) {
        User user = userService.findByUsername(authentication.getName());
        
        if (!userService.checkPassword(user, currentPassword)) {
            redirectAttributes.addFlashAttribute("error", "Mot de passe actuel incorrect");
            return "redirect:/user/profile";
        }
        
        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "Les nouveaux mots de passe ne correspondent pas");
            return "redirect:/user/profile";
        }
        
        userService.changePassword(user.getId(), newPassword);
        redirectAttributes.addFlashAttribute("success", "Mot de passe modifié avec succès !");
        return "redirect:/user/profile";
    }
}