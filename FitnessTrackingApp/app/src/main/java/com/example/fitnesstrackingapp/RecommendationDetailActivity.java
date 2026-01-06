package com.example.fitnesstrackingapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecommendationDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendation_detail);

        Recommendation recommendation = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            recommendation = getIntent().getSerializableExtra("recommendation", Recommendation.class);
        } else {
            recommendation = (Recommendation) getIntent().getSerializableExtra("recommendation");
        }
        
        if (recommendation != null) {
            TextView titleText = findViewById(R.id.tv_detail_title);
            TextView descriptionText = findViewById(R.id.tv_detail_description);
            TextView categoryText = findViewById(R.id.tv_detail_category);
            TextView reasonText = findViewById(R.id.tv_detail_reason);
            TextView whyRecommendedText = findViewById(R.id.tv_why_recommended);

            titleText.setText(recommendation.getTitle());
            descriptionText.setText(recommendation.getDescription());
            categoryText.setText("Category: " + recommendation.getCategory());
            reasonText.setText(recommendation.getReason());

            StringBuilder whyText = new StringBuilder();
            if (recommendation.getActivityType() != null) {
                whyText.append("• ").append(String.format(getString(R.string.activity_match), recommendation.getActivityType())).append("\n");
            }
            if (recommendation.getLocationType() != null) {
                whyText.append("• ").append(String.format(getString(R.string.location_match), recommendation.getLocationType())).append("\n");
            }
            whyText.append("• ").append(getString(R.string.age_appropriate));

            whyRecommendedText.setText(whyText.toString());
        }
    }
}

