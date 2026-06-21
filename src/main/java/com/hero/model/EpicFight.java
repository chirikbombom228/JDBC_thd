package com.hero.model;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Date;

public class EpicFight {
    private int id;
    private String name;
    private LocalDate dateFight;
    private String place;
    private String resultFight;

    public EpicFight(){}

    public EpicFight(int id, String name, LocalDate dateFight, String place, String resultFight) {
        this.id = id;
        this.name = name;
        this.dateFight = dateFight;
        this.place = place;
        this.resultFight = resultFight;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateFight() {
        return dateFight;
    }

    public void setDateFight(LocalDate dateFight) {
        this.dateFight = dateFight;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getResultFight() {
        return resultFight;
    }

    public void setResultFight(String resultFight) {
        this.resultFight = resultFight;
    }
}
