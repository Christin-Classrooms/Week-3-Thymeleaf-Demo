package com.example.Thymeleaf.Demo.Service;

import com.example.Thymeleaf.Demo.Model.Feature;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeatureService {
    public List<Feature> getFeatures() {
        return List.of(
                new Feature("Dynamic Stages", "Living and breathing stages where your actions affect the stage itself."),
                new Feature("Interactive Environment", "Nothing is safe, streetlights, stop signs, car doors use everything you can to become the greatest."),
                new Feature("Unlockable Character", "A starting roster of 18 that will increase as you progress and fight your way to the top"),
                new Feature("New Character Models", "Character models have been updated since the original release in 1994 utilizing and improving everything about each of the characters. RealFx brings the original characters to life like never before."),
                new Feature("Customizable Fighting Styles", "There was always one better than the rest in the original so in order to stop that from being the case you can upgrade, modify and adapt between fights to counter, defend and evade based on the fighters style.")
        );
    }
}
