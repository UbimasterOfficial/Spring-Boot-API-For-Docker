package com.testone.test1.dto;

import jakarta.persistence.Column;

public class CustomerDTO {
    private int id;
    private String name;
    private String address;
    private String contact;
    private boolean active;

    public CustomerDTO() {
    }

    public CustomerDTO(int id, String name, String address, String contact, boolean active) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.active = active;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "CustomerDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contact='" + contact + '\'' +
                ", active=" + active +
                '}';
    }
}
