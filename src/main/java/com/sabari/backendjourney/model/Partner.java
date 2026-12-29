package com.sabari.backendjourney.model;

public class Partner {
    private String name;
    private String status;
    private String email;
    private int id;

    public Partner() {}

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public Integer getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String toString() {
        return "Name: "
                + getName()
                + " \nEmail: "
                + getEmail()
                + " \nStatus: "
                + getStatus()
                + " \nId: "
                + getId();
    }
}
