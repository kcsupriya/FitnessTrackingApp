package com.example.fitnesstrackingapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;

public class LocationPermissionActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;
    private MaterialCheckBox consentCheckbox;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location_permission);

        dataManager = new DataManager(this);
        consentCheckbox = findViewById(R.id.cb_location_consent);
        MaterialButton enableLocationBtn = findViewById(R.id.btn_enable_location);
        MaterialButton skipBtn = findViewById(R.id.btn_skip);

        enableLocationBtn.setOnClickListener(v -> {
            if (!consentCheckbox.isChecked()) {
                consentCheckbox.setError(getString(R.string.location_permission_denied));
                return;
            }

            dataManager.setLocationConsent(true);
            
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION},
                        LOCATION_PERMISSION_REQUEST_CODE);
            } else {
                proceedToDashboard();
            }
        });

        skipBtn.setOnClickListener(v -> {
            dataManager.setLocationConsent(false);
            proceedToDashboard();
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                UserProfile profile = dataManager.getUserProfile();
                profile.setLocationTrackingEnabled(true);
                dataManager.saveUserProfile(profile);

                LocationService locationService = new LocationService(this);
                locationService.startTracking();
            } else {
                UserProfile profile = dataManager.getUserProfile();
                profile.setLocationTrackingEnabled(false);
                dataManager.saveUserProfile(profile);
            }
            proceedToDashboard();
        }
    }

    private void proceedToDashboard() {
        dataManager.setOnboardingComplete(true);
        Intent intent = new Intent(LocationPermissionActivity.this, DashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

