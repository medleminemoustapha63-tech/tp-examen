package com.fst.marketPlace.controller;

import com.fst.marketPlace.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private CarService carService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("recentCars", carService.getRecentCars(6));
        model.addAttribute("totalCars", carService.countAllCars());
        return "index";
    }
    
    @GetMapping("/about")
    public String about() {
        return "about";
    }
    
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}