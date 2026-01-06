package com.example.fitnesstrackingapp;

public class LocationStats {
    private int gymVisits;
    private int beachVisits;
    private int poolVisits;
    private long lastGymVisit;
    private long lastBeachVisit;
    private long lastPoolVisit;

    public LocationStats() {
        this.gymVisits = 0;
        this.beachVisits = 0;
        this.poolVisits = 0;
        this.lastGymVisit = 0;
        this.lastBeachVisit = 0;
        this.lastPoolVisit = 0;
    }

    public int getGymVisits() {
        return gymVisits;
    }

    public void setGymVisits(int gymVisits) {
        this.gymVisits = gymVisits;
    }

    public void incrementGymVisits() {
        this.gymVisits++;
        this.lastGymVisit = System.currentTimeMillis();
    }

    public int getBeachVisits() {
        return beachVisits;
    }

    public void setBeachVisits(int beachVisits) {
        this.beachVisits = beachVisits;
    }

    public void incrementBeachVisits() {
        this.beachVisits++;
        this.lastBeachVisit = System.currentTimeMillis();
    }

    public int getPoolVisits() {
        return poolVisits;
    }

    public void setPoolVisits(int poolVisits) {
        this.poolVisits = poolVisits;
    }

    public void incrementPoolVisits() {
        this.poolVisits++;
        this.lastPoolVisit = System.currentTimeMillis();
    }

    public long getLastGymVisit() {
        return lastGymVisit;
    }

    public void setLastGymVisit(long lastGymVisit) {
        this.lastGymVisit = lastGymVisit;
    }

    public long getLastBeachVisit() {
        return lastBeachVisit;
    }

    public void setLastBeachVisit(long lastBeachVisit) {
        this.lastBeachVisit = lastBeachVisit;
    }

    public long getLastPoolVisit() {
        return lastPoolVisit;
    }

    public void setLastPoolVisit(long lastPoolVisit) {
        this.lastPoolVisit = lastPoolVisit;
    }
}

