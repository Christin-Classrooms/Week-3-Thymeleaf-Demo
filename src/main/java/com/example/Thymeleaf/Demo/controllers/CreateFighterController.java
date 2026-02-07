package com.example.Thymeleaf.Demo.controllers;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Thymeleaf.Demo.data.FighterPool;
import com.example.Thymeleaf.Demo.Model.Fighter;

@Controller
public class CreateFighterController {

    @GetMapping("/fighters/create")
    public String showCreateForm(org.springframework.ui.Model model) {
        model.addAttribute("fighter", new Fighter());
        return "createFighter";
    }

    @PostMapping("/fighters/create")
    public String createFighter(
            @Valid @ModelAttribute("fighter") Fighter fighter,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "createFighter";
        }

        FighterPool.add(fighter);
        return "redirect:/fighters";
    }
}