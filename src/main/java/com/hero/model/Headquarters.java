package com.hero.model;

public class Headquarters {
    private int id;
    private String typeHq;
    private String address;
    private String securityLevel;

    public Headquarters() {}

    public Headquarters(int id, String type_hq, String address, String securityLevel) {
        this.id = id;
        this.typeHq = typeHq;
        this.address = address;
        this.securityLevel = securityLevel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTypeHq() {
        return typeHq;
    }

    public void setTypeHq(String typeHq) {
        this.typeHq = typeHq;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSecurityLevel() {
        return securityLevel;
    }

    public void setSecurityLevel(String securityLevel) {
        this.securityLevel = securityLevel;
    }
}
