package com.example.Thymeleaf.Demo.controllers;

import com.example.Thymeleaf.Demo.Model.Fighter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class FighterController {
    @GetMapping("/fighters")
    public String listFighters(Model model) {
        List<Fighter> fighters = CreateFighterController.getFighters();
        model.addAttribute("fighters", fighters);
        return "Fighters";
    }
}