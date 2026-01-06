package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dataManager = new DataManager(this);

        MaterialButton editProfileBtn = findViewById(R.id.btn_edit_profile);
        MaterialButton backBtn = findViewById(R.id.btn_back);

        editProfileBtn.setOnClickListener(v -> {
            // Reset onboarding to allow editing
            dataManager.setOnboardingComplete(false);
            Intent intent = new Intent(ProfileActivity.this, AgeInputActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        backBtn.setOnClickListener(v -> finish());

        loadProfileData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfileData();
    }

    private void loadProfileData() {
        UserProfile profile = dataManager.getUserProfile();

        TextView ageText = findViewById(R.id.tv_age_value);
        TextView activitiesText = findViewById(R.id.tv_activities_value);
        TextView locationTrackingText = findViewById(R.id.tv_location_tracking_value);
        TextView gymVisitsText = findViewById(R.id.tv_gym_visits);
        TextView beachVisitsText = findViewById(R.id.tv_beach_visits);
        TextView poolVisitsText = findViewById(R.id.tv_pool_visits);

        ageText.setText(String.valueOf(profile.getAge()));

        List<String> activities = profile.getActivities();
        if (activities != null && !activities.isEmpty()) {
            activitiesText.setText(String.join(", ", activities));
        } else {
            activitiesText.setText("None selected");
        }

        if (profile.isLocationTrackingEnabled()) {
            locationTrackingText.setText(getString(R.string.location_tracking_enabled));
        } else {
            locationTrackingText.setText(getString(R.string.location_tracking_disabled));
        }

        LocationStats stats = profile.getLocationStats();
        if (stats != null) {
            gymVisitsText.setText(String.valueOf(stats.getGymVisits()));
            beachVisitsText.setText(String.valueOf(stats.getBeachVisits()));
            poolVisitsText.setText(String.valueOf(stats.getPoolVisits()));
        } else {
            gymVisitsText.setText("0");
            beachVisitsText.setText("0");
            poolVisitsText.setText("0");
        }
    }
}

