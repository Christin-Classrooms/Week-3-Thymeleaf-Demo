package com.example.Thymeleaf.Demo.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.example.Thymeleaf.Demo.Model.Fighter;

public class FighterPool {

    private static final List<Fighter> fighters = new ArrayList<>();

    public static void add(Fighter fighter) {
        fighters.add(fighter);
    }

    public static List<Fighter> getAll() {
        return Collections.unmodifiableList(fighters);
    }
}