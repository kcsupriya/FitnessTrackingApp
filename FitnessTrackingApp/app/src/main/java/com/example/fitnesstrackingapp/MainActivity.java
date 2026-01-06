package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        DataManager dataManager = new DataManager(this);
        
        if (dataManager.isOnboardingComplete()) {
            Intent intent = new Intent(this, DashboardActivity.class);
            startActivity(intent);
        } else {
            Intent intent = new Intent(this, WelcomeActivity.class);
            startActivity(intent);
        }
        
        finish();
    }
}