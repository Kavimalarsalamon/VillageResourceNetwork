package com.village.model;

public class User {
    private String userId;
    private String name;
    private String village;
    private String phone;
    private String password;

    // Constructor
    public User(String userId, String name, String village, String phone, String password) {
        this.userId = userId;
        this.name = name;
        this.village = village;
        this.phone = phone;
        this.password = password;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getVillage() { return village; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }

    // toString
    @Override
    public String toString() {
        return "User{name='" + name + "', village='" + village + "', phone='" + phone + "'}";
    }
}