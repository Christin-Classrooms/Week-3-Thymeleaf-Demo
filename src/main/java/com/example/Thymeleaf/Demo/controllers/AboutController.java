package com.example.Thymeleaf.Demo.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String getAboutPage(Model model){

        model.addAttribute("message", "Tekken Reborn");
        model.addAttribute("message2", "An epic fighting game where legendary warriors clash...");
        model.addAttribute("message3", "Our Application is comming soon!...");

        return "About";
    }
}
