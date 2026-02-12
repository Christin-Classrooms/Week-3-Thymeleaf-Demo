package com.example.Thymeleaf.Demo.controllers;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.Thymeleaf.Demo.data.FighterPool;
import com.example.Thymeleaf.Demo.Model.Fighter;

@Controller
@RequestMapping("/fighters")
public class CreateFighterController {

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("fighter", new Fighter());
        return "createFighter";
    }

    // ✅ POST method to process registration and add to pool
    @PostMapping("/create")
    public String createFighter(@Valid @ModelAttribute("fighter") Fighter fighter,
                                BindingResult bindingResult) {

        // If validation fails, return user to form with errors
        if (bindingResult.hasErrors()) {
            return "createFighter";
        }

        // Add fighter to the pool
        FighterPool.add(fighter);

        // Redirect on success
        return "redirect:/fighters/list";
    }
}
