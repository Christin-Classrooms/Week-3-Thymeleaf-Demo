package com.example.Thymeleaf.Demo.Model;

public class Player {

    private int id;
    private String name;
    private String position;
    private String email;
    private boolean online;

    // No-argument constructor
    public Player() {
    }

    // Constructor with parameters
    public Player(int id, String name, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.email = email;
        this.online = online;
    }

    // Getter and Setter for id
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", email='" + email + '\'' +
                ", online=" + online +
                '}';
    }
}

