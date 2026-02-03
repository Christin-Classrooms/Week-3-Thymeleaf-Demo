package com.example.Thymeleaf.Demo.Service;

import org.springframework.stereotype.Service;
import com.example.Thymeleaf.Demo.Model.Character;
import java.util.List;

@Service
public class CharacterService {
    public List<Character> getCharacters() {
        return List.of(
                new Character("Anna Williams", "Ireland", "Koppojutsu/Aikido"),
                new Character("Armor King I", "Mexico", "Lucha Libre"),
                new Character("Devil", "N/A", "N/A"),
                new Character("Ganryu", "Japan", "Karate"),
                new Character("Heihachi Mishima", "Japan", "Karate"),
                new Character("Jack", "Russia", "Power/Robot"),
                new Character("Kazuya Mishima", "Japan (renounced)", "Karate"),
                new Character("King I", "Mexico", "Lucha Libre"),
                new Character("Kuma I", "Japan", "N/A"),
                new Character("Kunimitsu", "Japan", "N/A"),
                new Character("Marshall Law", "USA", "Jeet Kune Do"),
                new Character("Lee Chaolan (Violet)", "China/Japan", "N/A"),
                new Character("Michelle Chang", "USA/China", "Bajiquan"),
                new Character("Nina Williams", "Ireland", "Koppojutsu/Aikido"),
                new Character("Paul Phoenix", "USA", "Judo/Ninjutsu"),
                new Character("Proto. Jack", "Russia", "Power/Robot"),
                new Character("Wang Jinrei", "China", "N/A"),
                new Character("Yoshimitsu", "Japan", "Ninjutsu")
        );
    }
}
