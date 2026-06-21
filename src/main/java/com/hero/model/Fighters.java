package com.hero.model;

public class Fighters {
    private int id;
    private int heroId;
    private int fightId;

    public Fighters(){}

    public Fighters(int id, int heroId, int fightId) {
        this.id = id;
        this.heroId = heroId;
        this.fightId = fightId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHeroId() {
        return heroId;
    }

    public void setHeroId(int heroId) {
        this.heroId = heroId;
    }

    public int getFightId() {
        return fightId;
    }

    public void setFightId(int fightId) {
        this.fightId = fightId;
    }
}
