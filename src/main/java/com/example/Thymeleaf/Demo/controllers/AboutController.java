package com.example.Thymeleaf.Demo.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("gameTitle", "Tekken Reborn");
        model.addAttribute("description", "Tekken Reborn is an epic fighting game where legendary warriors clash. " +
                "Master unique combos, explore dynamic arenas, and battle your friends or AI opponents in thrilling matches. " +
                "Experience rich graphics and immersive gameplay that keeps you on the edge of your seat!");
        return "about"; // This maps to about.html template
    }
}