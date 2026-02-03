package com.example.Thymeleaf.Demo.controllers;

import com.example.Thymeleaf.Demo.Service.CharacterService;
import com.example.Thymeleaf.Demo.Service.FeatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @Autowired
    private FeatureService featureService;

    @Autowired
    private CharacterService characterService;

    @GetMapping("/about")
    public String getAbout(Model model) {

        model.addAttribute("features", featureService.getFeatures());
        model.addAttribute("characters", characterService.getCharacters());

        return "About";
    }
}
