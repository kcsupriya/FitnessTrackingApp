package com.example.fitnesstrackingapp;

import java.util.ArrayList;
import java.util.List;

public class UserProfile {
    private int age;
    private List<String> activities;
    private boolean locationTrackingEnabled;
    private LocationStats locationStats;

    public UserProfile() {
        this.activities = new ArrayList<>();
        this.locationStats = new LocationStats();
    }

    public UserProfile(int age, List<String> activities, boolean locationTrackingEnabled) {
        this.age = age;
        this.activities = activities != null ? activities : new ArrayList<>();
        this.locationTrackingEnabled = locationTrackingEnabled;
        this.locationStats = new LocationStats();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<String> getActivities() {
        return activities;
    }

    public void setActivities(List<String> activities) {
        this.activities = activities;
    }

    public boolean isLocationTrackingEnabled() {
        return locationTrackingEnabled;
    }

    public void setLocationTrackingEnabled(boolean locationTrackingEnabled) {
        this.locationTrackingEnabled = locationTrackingEnabled;
    }

    public LocationStats getLocationStats() {
        return locationStats;
    }

    public void setLocationStats(LocationStats locationStats) {
        this.locationStats = locationStats;
    }
}

