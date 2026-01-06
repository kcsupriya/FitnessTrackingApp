package com.example.fitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private DataManager dataManager;
    private RecommendationEngine recommendationEngine;
    private RecyclerView recommendationsRecyclerView;
    private RecommendationAdapter adapter;
    private TextView emptyStateText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dataManager = new DataManager(this);
        recommendationEngine = new RecommendationEngine();

        MaterialButton profileBtn = findViewById(R.id.btn_profile);
        recommendationsRecyclerView = findViewById(R.id.rv_recommendations);
        emptyStateText = findViewById(R.id.tv_empty_state);

        profileBtn.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        loadRecommendations();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRecommendations();
    }

    private void loadRecommendations() {
        UserProfile profile = dataManager.getUserProfile();
        List<Recommendation> recommendations = recommendationEngine.generateRecommendations(profile);

        if (recommendations.isEmpty()) {
            recommendationsRecyclerView.setVisibility(View.GONE);
            emptyStateText.setVisibility(View.VISIBLE);
        } else {
            recommendationsRecyclerView.setVisibility(View.VISIBLE);
            emptyStateText.setVisibility(View.GONE);

            adapter = new RecommendationAdapter(recommendations, recommendation -> {
                Intent intent = new Intent(DashboardActivity.this, RecommendationDetailActivity.class);
                intent.putExtra("recommendation", recommendation);
                startActivity(intent);
            });

            recommendationsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            recommendationsRecyclerView.setAdapter(adapter);
        }
    }
}

