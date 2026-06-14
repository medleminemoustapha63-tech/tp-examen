package com.fst.marketPlace.controller;

import com.fst.marketPlace.dto.UserDTO;
import com.fst.marketPlace.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "logout", required = false) String logout,
                                Model model) {
        if (error != null) {
            model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
        }
        if (logout != null) {
            model.addAttribute("message", "Vous avez été déconnecté avec succès");
        }
        return "login";
    }
    
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userDTO", new UserDTO());
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(@Valid UserDTO userDTO,
                               @RequestParam(required = false, defaultValue = "ROLE_ACHETEUR") String role,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        
        // Vérifier les erreurs de validation
        if (result.hasErrors()) {
            return "register";
        }
        
        // Vérifier si les mots de passe correspondent
        if (!userDTO.getPassword().equals(userDTO.getConfirmPassword())) {
            redirectAttributes.addFlashAttribute("error", "Les mots de passe ne correspondent pas");
            return "redirect:/register";
        }
        
        // Vérifier si l'email existe déjà
        if (userService.existsByEmail(userDTO.getEmail())) {
            redirectAttributes.addFlashAttribute("error", "Cet email est déjà utilisé");
            return "redirect:/register";
        }
        
        // Vérifier si le nom d'utilisateur existe déjà
        if (userService.existsByUsername(userDTO.getUsername())) {
            redirectAttributes.addFlashAttribute("error", "Ce nom d'utilisateur est déjà pris");
            return "redirect:/register";
        }
        
        try {
            // Enregistrer l'utilisateur avec le rôle sélectionné
            userService.registerUser(userDTO, role);
            redirectAttributes.addFlashAttribute("success", "Inscription réussie ! Veuillez vous connecter.");
            return "redirect:/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'inscription : " + e.getMessage());
            return "redirect:/register";
        }
    }
}