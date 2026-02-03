package com.example.Thymeleaf.Demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    // This method handles GET requests to the "/about" URL
    @GetMapping("/about")
    public String getAboutPage(Model model){
        // Add an attribute to the model to be used in the view
        model.addAttribute("info", "This is the About Page of the Thymeleaf Demo");
        
        return "About";
    }
}
