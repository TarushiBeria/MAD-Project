package com.example.project;

public class User {
    private String key, name, pass;
    private int role;

    public User(String key, String name, String pass, int role){
        this.key = key;
        this.name = name;
        this.pass = pass;
        this.role = role;
    }

    public User(){

    }

    public String getKey() {return key;}

    public void setKey(String key) {
        this.key = key;
    }

    public String getname() {return name;}

    public void setname(String name) {
        this.name = name;
    }

    public String getpass() {return pass;}

    public void setpass(String pass) {
        this.pass = pass;
    }

    public int getrole() {return role;}

    public void setrole(int role) {
        this.role = role;
    }
}
