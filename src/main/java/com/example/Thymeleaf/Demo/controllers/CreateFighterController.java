package com.example.Thymeleaf.Demo.controllers;

import com.example.Thymeleaf.Demo.Model.Fighter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CreateFighterController {
    // store fighters in memory
    private static List<Fighter> fighters = new ArrayList<>();

    // display fighter form
    @GetMapping("/create-fighter")
    public String showCreateFighterForm(Model model) {
        model.addAttribute("fighter", new Fighter());
        return "CreateFighter";
    }

    // process fighter registration
    @PostMapping("/create-fighter")
    public String createFighter(
        @RequestParam String name,
        @RequestParam String healthStr,
        @RequestParam String damageStr,
        @RequestParam String resistanceStr,
        Model model,
        RedirectAttributes redirectAttributes
    ){
        boolean hasError = false;
        StringBuilder errorMessage = new StringBuilder();

        // validate name
        if (name == null || name.trim().isEmpty()) {
            errorMessage.append("Name is required.");
            hasError = true;
        }

        // validate health is more than 1000 but less than 1500
        int health = 0;
        if (healthStr == null || healthStr.trim().isEmpty()) {
            errorMessage.append("Health must be between 1000 and 1500.");
            hasError = true;
        } else {
            try {
                health = Integer.parseInt(healthStr);
                if (health <= 1000 || health >= 1500) {
                    errorMessage.append("Health must be more than 1000 but less than 1500.");
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                errorMessage.append("Health must be a valid number.");
                hasError = true;
            }
        }

        // validate damage is less than 100
        int damage = 0;
        if (damageStr == null || damageStr.trim().isEmpty()) {
            errorMessage.append("Damage must be between 1 and 100.");
            hasError = true;
        } else {
            try {
                damage = Integer.parseInt(damageStr);
                if (damage >= 100) {
                    errorMessage.append("Damage must be less than 100.");
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                errorMessage.append("Damage must be a valid number.");
                hasError = true;
            }
        }

        // validate resistance is between 0 and 10 and must be a double value
        double resistance = 0;
        if (resistanceStr == null || resistanceStr.trim().isEmpty()) {
            errorMessage.append("Resistance must be between 0 and 10.");
            hasError = true;
        } else {
            try {
                resistance = Double.parseDouble(resistanceStr);
                if (resistance < 0 || resistance > 10) {
                    errorMessage.append("Resistance must be between 0 and 10.");
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                errorMessage.append("Resistance must be a valid number.");
                hasError = true;
            }
        }

        // validation errors, return form with error messages
        if (hasError) {
            model.addAttribute("errorMessage", errorMessage.toString());
            model.addAttribute("name", name);
            model.addAttribute("health", healthStr);
            model.addAttribute("damage", damageStr);
            model.addAttribute("resistance", resistanceStr);
            return "CreateFighter";
        }

        // create fighter and add to list
        Fighter fighter = new Fighter(name, health, damage, resistance);
        fighters.add(fighter);

        // redirect to fighter list with success message
        redirectAttributes.addFlashAttribute("success", "Fighter '" + name + "' created successfully!");
        return "redirect:/fighters";
    }

    // display list of fighters
    public static List<Fighter> getFighters() {
        return fighters;
    }
}