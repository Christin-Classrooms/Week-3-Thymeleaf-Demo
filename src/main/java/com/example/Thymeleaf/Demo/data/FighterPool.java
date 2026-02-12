package com.example.Thymeleaf.Demo.data;

import com.example.Thymeleaf.Demo.Model.Fighter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FighterPool {

    private static final List<Fighter> fighters = new ArrayList<>();

    public static void add(Fighter fighter) {
        fighters.add(fighter);
    }

    public static List<Fighter> getAll() {
        return Collections.unmodifiableList(fighters);
    }
}
