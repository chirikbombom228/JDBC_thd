package com.hero.model;

public class Hero {
    private int id;
    private int enemyId;
    private int headquarterId;
    private String name;
    private String realPerson;
    private String roleHero;

    public Hero() {}

    public Hero (int id, int enemyId, int headquarterId, String name, String realPerson, String roleHero) {
        this.id = id;
        this.enemyId = enemyId;
        this.headquarterId = headquarterId;
        this.name = name;
        this.realPerson = realPerson;
        this.roleHero = roleHero;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEnemyId() {
        return enemyId;
    }

    public void setEnemyId(int enemyId) {
        this.enemyId = enemyId;
    }

    public int getHeadquarterId() {
        return headquarterId;
    }

    public void setHeadquarterId(int headquarterId) {
        this.headquarterId = headquarterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRealPerson() {
        return realPerson;
    }

    public void setRealPerson(String realPerson) {
        this.realPerson = realPerson;
    }

    public String getRoleHero() {
        return roleHero;
    }

    public void setRoleHero(String roleHero) {
        this.roleHero = roleHero;
    }
}
