package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import java.util.ArrayList;
import java.util.List;

public class ActivitySelectionActivity extends AppCompatActivity {

    private List<MaterialCheckBox> activityCheckboxes;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection);

        dataManager = new DataManager(this);
        activityCheckboxes = new ArrayList<>();

        MaterialCheckBox gymCheckbox = findViewById(R.id.cb_gym);
        MaterialCheckBox swimmingCheckbox = findViewById(R.id.cb_swimming);
        MaterialCheckBox hikingCheckbox = findViewById(R.id.cb_hiking);
        MaterialCheckBox runningCheckbox = findViewById(R.id.cb_running);
        MaterialCheckBox beachCheckbox = findViewById(R.id.cb_beach);

        activityCheckboxes.add(gymCheckbox);
        activityCheckboxes.add(swimmingCheckbox);
        activityCheckboxes.add(hikingCheckbox);
        activityCheckboxes.add(runningCheckbox);
        activityCheckboxes.add(beachCheckbox);

        MaterialButton continueBtn = findViewById(R.id.btn_continue);

        continueBtn.setOnClickListener(v -> {
            List<String> selectedActivities = new ArrayList<>();
            
            if (gymCheckbox.isChecked()) {
                selectedActivities.add("Gym");
            }
            if (swimmingCheckbox.isChecked()) {
                selectedActivities.add("Swimming");
            }
            if (hikingCheckbox.isChecked()) {
                selectedActivities.add("Hiking");
            }
            if (runningCheckbox.isChecked()) {
                selectedActivities.add("Running");
            }
            if (beachCheckbox.isChecked()) {
                selectedActivities.add("Beach");
            }

            if (selectedActivities.isEmpty()) {
                Toast.makeText(this, R.string.activity_error, Toast.LENGTH_SHORT).show();
                return;
            }

            UserProfile profile = dataManager.getUserProfile();
            profile.setActivities(selectedActivities);
            dataManager.saveUserProfile(profile);

            Intent intent = new Intent(ActivitySelectionActivity.this, LocationPermissionActivity.class);
            startActivity(intent);
        });
    }
}

