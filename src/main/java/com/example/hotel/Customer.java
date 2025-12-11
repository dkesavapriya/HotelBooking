package com.example.hotel;

public class Customer {

    private int id;          // database ID
    private String name;
    private String phone;    // optional phone number

    // Constructor without ID (for new customers)
    public Customer(String name) {
        this.name = name;
        this.phone = "-"; // default phone
    }

    // Constructor with phone
    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // ID getter and setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Name getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Phone getter and setter
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', phone='" + phone + "'}";
    }
}
