package com.testone.test1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.ArrayList;

@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @Column(name="customer_id")
    private int id;

    @Column(name = "name")
    private String name;

    private String address;
    private String contact;

    @Column(columnDefinition = "TINYINT default 1")
    private boolean active;

    public Customer() {
    }

    public Customer(int id, String name, String address, String contact, boolean active) {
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
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contact='" + contact + '\'' +
                ", active=" + active +
                '}';
    }
}


