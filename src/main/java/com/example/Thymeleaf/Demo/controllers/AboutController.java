package com.example.Thymeleaf.Demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String getAbout(Model model){

        // Title
        model.addAttribute("title", "Tekken Reborn");

        // Description
        String description = "Get ready to fight with your favorite characters in an exciting new game!";
        model.addAttribute("description", description);

        // Features
        List<String> features = Arrays.asList(
                "Lots of characters to play with",
                "Cool arenas to fight in",
                "Fun story mode",
                "Play online with other players"
        );
        model.addAttribute("features", features);

        return "About";
    }

}