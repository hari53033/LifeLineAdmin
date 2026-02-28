package com.example.lifelineadmin;

public class User {
    // Variable names MUST match the keys pushed from your User App
    String name, blood, contact;
    double lat, lon;

    public User() {} // Required for Firebase

    public String getName() { return name; }
    public String getBlood() { return blood; }
    public String getContact() { return contact; }
    public double getLat() { return lat; }
    public double getLon() { return lon; }
}