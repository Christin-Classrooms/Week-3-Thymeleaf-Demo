package com.example.Thymeleaf.Demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.Thymeleaf.Demo.data.FighterPool;

@Controller
public class FighterController {

    @GetMapping("/fighters/list")
    public String listFighters(Model model) {
        model.addAttribute("fighters", FighterPool.getAll());
        return "fighters";
    }
}
