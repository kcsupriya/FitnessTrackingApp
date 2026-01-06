package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AgeInputActivity extends AppCompatActivity {

    private TextInputEditText ageInput;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_age_input);

        dataManager = new DataManager(this);
        ageInput = findViewById(R.id.et_age);
        MaterialButton continueBtn = findViewById(R.id.btn_continue);

        continueBtn.setOnClickListener(v -> {
            String ageStr = ageInput.getText().toString().trim();
            
            if (TextUtils.isEmpty(ageStr)) {
                ageInput.setError(getString(R.string.age_error));
                return;
            }

            try {
                int age = Integer.parseInt(ageStr);
                if (age < 13 || age > 100) {
                    ageInput.setError(getString(R.string.age_error));
                    return;
                }

                UserProfile profile = dataManager.getUserProfile();
                profile.setAge(age);
                dataManager.saveUserProfile(profile);

                Intent intent = new Intent(AgeInputActivity.this, ActivitySelectionActivity.class);
                startActivity(intent);
            } catch (NumberFormatException e) {
                ageInput.setError(getString(R.string.age_error));
            }
        });
    }
}

