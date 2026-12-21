package com.damacloid.camel.model;

public class Customer {

    private String id;
    private String name;
    private String email;

    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isValid() {
        return id != null && !id.isBlank()
                && name != null && !name.isBlank()
                && email != null && email.contains("@");
    }

    public String toJson() {
        return "{"
                + "\"id\":\"" + id + "\","
                + "\"name\":\"" + name + "\","
                + "\"email\":\"" + email + "\""
                + "}";
    }

    @Override
    public String toString() {
        return id + "," + name + "," + email;
    }
}