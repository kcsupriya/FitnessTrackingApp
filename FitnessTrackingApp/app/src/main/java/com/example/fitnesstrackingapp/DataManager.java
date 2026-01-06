package com.example.fitnesstrackingapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String PREFS_NAME = "FitWearPrefs";
    private static final String KEY_USER_PROFILE = "user_profile";
    private static final String KEY_ONBOARDING_COMPLETE = "onboarding_complete";
    private static final String KEY_LOCATION_CONSENT = "location_consent";
    
    private SharedPreferences prefs;
    private Gson gson;

    public DataManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveUserProfile(UserProfile profile) {
        String json = gson.toJson(profile);
        prefs.edit().putString(KEY_USER_PROFILE, json).apply();
    }

    public UserProfile getUserProfile() {
        String json = prefs.getString(KEY_USER_PROFILE, null);
        if (json == null) {
            return new UserProfile();
        }
        return gson.fromJson(json, UserProfile.class);
    }

    public void setOnboardingComplete(boolean complete) {
        prefs.edit().putBoolean(KEY_ONBOARDING_COMPLETE, complete).apply();
    }

    public boolean isOnboardingComplete() {
        return prefs.getBoolean(KEY_ONBOARDING_COMPLETE, false);
    }

    public void setLocationConsent(boolean consented) {
        prefs.edit().putBoolean(KEY_LOCATION_CONSENT, consented).apply();
    }

    public boolean hasLocationConsent() {
        return prefs.getBoolean(KEY_LOCATION_CONSENT, false);
    }

}

