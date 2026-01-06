package com.example.fitnesstrackingapp;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;

public class LocationService {
    private Context context;
    private LocationManager locationManager;
    private LocationListener locationListener;
    private DataManager dataManager;
    private boolean isTracking;

    public LocationService(Context context) {
        this.context = context;
        this.locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        this.dataManager = new DataManager(context);
        this.isTracking = false;
    }

    public void startTracking() {
        if (!dataManager.hasLocationConsent()) {
            return;
        }

        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) 
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        if (isTracking) {
            return;
        }

        locationListener = new LocationListener() {
            @Override
            public void onLocationChanged(Location location) {
                detectLocationPattern(location);
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {}

            @Override
            public void onProviderEnabled(String provider) {}

            @Override
            public void onProviderDisabled(String provider) {}
        };

        try {
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                60000,
                100,
                locationListener
            );
            isTracking = true;
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    public void stopTracking() {
        if (locationListener != null && locationManager != null) {
            locationManager.removeUpdates(locationListener);
            isTracking = false;
        }
    }

    private void detectLocationPattern(Location location) {
        UserProfile profile = dataManager.getUserProfile();
        if (profile == null) {
            return;
        }

        LocationStats stats = profile.getLocationStats();
        if (stats == null) {
            stats = new LocationStats();
            profile.setLocationStats(stats);
        }


        long currentTime = System.currentTimeMillis();
        
        if (isGymTime(currentTime)) {
            stats.incrementGymVisits();
        }
        
        if (isBeachTime(currentTime)) {
            stats.incrementBeachVisits();
        }
        
        if (isPoolTime(currentTime)) {
            stats.incrementPoolVisits();
        }

        profile.setLocationStats(stats);
        dataManager.saveUserProfile(profile);
    }

    private boolean isGymTime(long time) {
        int hour = (int) ((time / (1000 * 60 * 60)) % 24);
        return (hour >= 6 && hour <= 10) || (hour >= 17 && hour <= 21);
    }

    private boolean isBeachTime(long time) {
        int hour = (int) ((time / (1000 * 60 * 60)) % 24);
        return hour >= 12 && hour <= 18;
    }

    private boolean isPoolTime(long time) {
        int hour = (int) ((time / (1000 * 60 * 60)) % 24);
        return hour >= 14 && hour <= 20;
    }

    public boolean isTracking() {
        return isTracking;
    }
}

