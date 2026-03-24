package org.example.cviko7_springboot;

public class User {
    private String name;
    private boolean admin = false;

    public User(String name) {
        this.name = name;
    }

    public User(String name, boolean admin) {
        this.name = name;
        this.admin = admin;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAdmin(boolean admin) {

    }
    public String getName() {
        return name;
    }
    public boolean isAdmin() {
        return admin;
    }
}
