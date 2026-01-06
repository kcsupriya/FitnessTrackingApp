package com.example.fitnesstrackingapp;

import java.io.Serializable;

public class Recommendation implements Serializable {
    private String id;
    private String title;
    private String description;
    private String category;
    private String activityType;
    private String locationType;
    private String imageUrl;
    private String reason;
    private int priority;

    public Recommendation() {
    }

    public Recommendation(String id, String title, String description, String category, 
                         String activityType, String locationType, String reason, int priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.activityType = activityType;
        this.locationType = locationType;
        this.reason = reason;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getLocationType() {
        return locationType;
    }

    public void setLocationType(String locationType) {
        this.locationType = locationType;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
}

