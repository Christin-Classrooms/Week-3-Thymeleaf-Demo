package com.example.Thymeleaf.Demo.Model;

public class Character {
    private String name;
    private String origin;
    private String style;

    public Character(String name, String origin, String style) {
        this.name = name;
        this.origin = origin;
        this.style = style;
    }

    public String getName() {
        return name;
    }

    public String getOrigin() {
        return origin;
    }

    public String getStyle() {
        return style;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void setStyle(String style) {
        this.style = style;
    }
}
