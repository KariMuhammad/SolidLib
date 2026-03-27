package com.library.model;

public class User {
    private String name;
    private boolean premium;

    public User(String name) {
        this(name, false);
    }

    public User(String name, boolean premium) {
        this.name = name;
        this.premium = premium;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }
}
