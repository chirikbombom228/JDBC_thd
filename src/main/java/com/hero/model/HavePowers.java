package com.hero.model;

public class HavePowers {
    private int id;
    private int powerId;
    private int heroId;
    private String descriptionOfPower;

    public HavePowers(){}

    public HavePowers (int id, int powerId, int heroId, String descriptionOfPower) {
        this.id = id;
        this.powerId = powerId;
        this.heroId = heroId;
        this.descriptionOfPower = descriptionOfPower;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPowerId() {
        return powerId;
    }

    public void setPowerId(int powerId) {
        this.powerId = powerId;
    }

    public int getHeroId() {
        return heroId;
    }

    public void setHeroId(int heroId) {
        this.heroId = heroId;
    }

    public String getDescriptionOfPower() {
        return descriptionOfPower;
    }

    public void setDescriptionOfPower(String descriptionOfPower) {
        this.descriptionOfPower = descriptionOfPower;
    }
}
