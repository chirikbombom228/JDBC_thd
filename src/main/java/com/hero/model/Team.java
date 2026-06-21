package com.hero.model;

public class Team {
    private int id;
    private String nameTeam;
    private int heroId;
    private String typeTeam;
    private String roleMember;

    public Team(){}

    public Team(int id, String nameTeam, int heroId, String typeTeam, String roleMember) {
        this.id = id;
        this.nameTeam = nameTeam;
        this.heroId = heroId;
        this.typeTeam = typeTeam;
        this.roleMember = roleMember;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameTeam() {
        return nameTeam;
    }

    public void setNameTeam(String nameTeam) {
        this.nameTeam = nameTeam;
    }

    public int getHeroId() {
        return heroId;
    }

    public void setHeroId(int heroId) {
        this.heroId = heroId;
    }

    public String getTypeTeam() {
        return typeTeam;
    }

    public void setTypeTeam(String typeTeam) {
        this.typeTeam = typeTeam;
    }

    public String getRoleMember() {
        return roleMember;
    }

    public void setRoleMember(String roleMember) {
        this.roleMember = roleMember;
    }
}
