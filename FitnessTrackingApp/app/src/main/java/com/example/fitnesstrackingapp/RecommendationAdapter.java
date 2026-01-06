package com.example.fitnesstrackingapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class RecommendationAdapter extends RecyclerView.Adapter<RecommendationAdapter.ViewHolder> {

    private List<Recommendation> recommendations;
    private OnRecommendationClickListener listener;

    public interface OnRecommendationClickListener {
        void onRecommendationClick(Recommendation recommendation);
    }

    public RecommendationAdapter(List<Recommendation> recommendations, OnRecommendationClickListener listener) {
        this.recommendations = recommendations;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recommendation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Recommendation recommendation = recommendations.get(position);
        holder.titleText.setText(recommendation.getTitle());
        holder.descriptionText.setText(recommendation.getDescription());
        holder.categoryText.setText(recommendation.getCategory());
        
        String reason = recommendation.getReason();
        if (reason != null && !reason.isEmpty()) {
            holder.reasonText.setText(reason);
            holder.reasonText.setVisibility(View.VISIBLE);
        } else {
            holder.reasonText.setVisibility(View.GONE);
        }

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRecommendationClick(recommendation);
            }
        });
    }

    @Override
    public int getItemCount() {
        return recommendations.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardView;
        TextView titleText;
        TextView descriptionText;
        TextView categoryText;
        TextView reasonText;

        ViewHolder(View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.card_recommendation);
            titleText = itemView.findViewById(R.id.tv_title);
            descriptionText = itemView.findViewById(R.id.tv_description);
            categoryText = itemView.findViewById(R.id.tv_category);
            reasonText = itemView.findViewById(R.id.tv_reason);
        }
    }
}

