package com.hero.model;

public class SuperPowers {
    private int id;
    private String namePower;

    public SuperPowers(){}

    public SuperPowers (int id, String namePower) {
        this.id = id;
        this.namePower = namePower;
    }

    public int getId() {return id;}

    public void setId(int id) {
        this.id = id;
    }

    public String getNamePower() {
        return namePower;
    }

    public void setNamePower(String namePower) {
        this.namePower = namePower;
    }
}
