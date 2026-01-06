package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import com.google.android.material.button.MaterialButton;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        MaterialButton getStartedBtn = findViewById(R.id.btn_get_started);
        getStartedBtn.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, AgeInputActivity.class);
            startActivity(intent);
        });
    }
}

