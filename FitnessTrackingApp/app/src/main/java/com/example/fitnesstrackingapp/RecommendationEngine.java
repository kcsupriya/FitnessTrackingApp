package com.example.fitnesstrackingapp;

import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {
    
    public List<Recommendation> generateRecommendations(UserProfile profile) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        // Generate recommendations based on activities
        for (String activity : profile.getActivities()) {
            recommendations.addAll(getRecommendationsForActivity(activity, profile.getAge()));
        }
        
        if (profile.isLocationTrackingEnabled() && profile.getLocationStats() != null) {
            LocationStats stats = profile.getLocationStats();
            
            if (stats.getGymVisits() > 0) {
                recommendations.addAll(getRecommendationsForLocation("gym", profile.getAge()));
            }
            if (stats.getBeachVisits() > 0) {
                recommendations.addAll(getRecommendationsForLocation("beach", profile.getAge()));
            }
            if (stats.getPoolVisits() > 0) {
                recommendations.addAll(getRecommendationsForLocation("pool", profile.getAge()));
            }
        }
        
        recommendations.sort((a, b) -> Integer.compare(b.getPriority(), a.getPriority()));
        
        return recommendations;
    }
    
    private List<Recommendation> getRecommendationsForActivity(String activity, int age) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        switch (activity.toLowerCase()) {
            case "gym":
            case "fitness":
                recommendations.add(new Recommendation(
                    "gym_1", "Performance Training Shorts",
                    "Moisture-wicking shorts perfect for intense gym sessions",
                    "Bottoms", "Gym", null,
                    "Matches your gym activity preferences",
                    8
                ));
                recommendations.add(new Recommendation(
                    "gym_2", "Compression T-Shirt",
                    "Breathable compression top for optimal performance",
                    "Tops", "Gym", null,
                    "Ideal for your fitness routine",
                    7
                ));
                recommendations.add(new Recommendation(
                    "gym_3", "Training Shoes",
                    "Supportive athletic shoes designed for gym workouts",
                    "Footwear", "Gym", null,
                    "Perfect for your gym activities",
                    9
                ));
                break;
                
            case "swimming":
                recommendations.add(new Recommendation(
                    "swim_1", "Swim Trunks",
                    "Quick-dry swimwear with UV protection",
                    "Swimwear", "Swimming", null,
                    "Essential for your swimming activities",
                    9
                ));
                recommendations.add(new Recommendation(
                    "swim_2", "Swim Goggles",
                    "Anti-fog goggles for clear underwater vision",
                    "Accessories", "Swimming", null,
                    "Perfect companion for swimming",
                    7
                ));
                recommendations.add(new Recommendation(
                    "swim_3", "Swim Cap",
                    "Silicone swim cap for hair protection",
                    "Accessories", "Swimming", null,
                    "Recommended for regular swimmers",
                    6
                ));
                break;
                
            case "hiking":
                recommendations.add(new Recommendation(
                    "hike_1", "Hiking Boots",
                    "Durable waterproof boots for trail adventures",
                    "Footwear", "Hiking", null,
                    "Essential for your hiking activities",
                    10
                ));
                recommendations.add(new Recommendation(
                    "hike_2", "Hiking Pants",
                    "Weather-resistant pants with multiple pockets",
                    "Bottoms", "Hiking", null,
                    "Perfect for outdoor hiking",
                    8
                ));
                recommendations.add(new Recommendation(
                    "hike_3", "Hiking Backpack",
                    "Lightweight backpack with hydration system",
                    "Accessories", "Hiking", null,
                    "Ideal for long hiking trips",
                    7
                ));
                break;
                
            case "running":
                recommendations.add(new Recommendation(
                    "run_1", "Running Shorts",
                    "Lightweight shorts with built-in compression",
                    "Bottoms", "Running", null,
                    "Designed for your running activities",
                    9
                ));
                recommendations.add(new Recommendation(
                    "run_2", "Running T-Shirt",
                    "Breathable moisture-wicking running top",
                    "Tops", "Running", null,
                    "Perfect for your running routine",
                    8
                ));
                recommendations.add(new Recommendation(
                    "run_3", "Running Shoes",
                    "Cushioned running shoes for optimal comfort",
                    "Footwear", "Running", null,
                    "Essential for runners",
                    10
                ));
                break;
                
            case "beach":
                recommendations.add(new Recommendation(
                    "beach_1", "Beach Shorts",
                    "Quick-dry shorts perfect for beach activities",
                    "Bottoms", "Beach", null,
                    "Ideal for your beach activities",
                    8
                ));
                recommendations.add(new Recommendation(
                    "beach_2", "Rash Guard",
                    "UV-protective top for water sports",
                    "Tops", "Beach", null,
                    "Perfect for beach and water activities",
                    7
                ));
                break;
        }
        
        return recommendations;
    }
    
    private List<Recommendation> getRecommendationsForLocation(String location, int age) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        switch (location.toLowerCase()) {
            case "gym":
                recommendations.add(new Recommendation(
                    "loc_gym_1", "Gym Bag",
                    "Spacious gym bag with separate compartments",
                    "Accessories", null, "Gym",
                    "Based on your frequent gym visits",
                    8
                ));
                recommendations.add(new Recommendation(
                    "loc_gym_2", "Gym Towel",
                    "Microfiber towel for post-workout",
                    "Accessories", null, "Gym",
                    "Recommended based on your gym activity patterns",
                    6
                ));
                break;
                
            case "beach":
                recommendations.add(new Recommendation(
                    "loc_beach_1", "Beach Sandals",
                    "Comfortable sandals for beach walks",
                    "Footwear", null, "Beach",
                    "Based on your beach visit patterns",
                    7
                ));
                recommendations.add(new Recommendation(
                    "loc_beach_2", "Beach Hat",
                    "Wide-brimmed hat with UPF protection",
                    "Accessories", null, "Beach",
                    "Perfect for your frequent beach visits",
                    8
                ));
                break;
                
            case "pool":
                recommendations.add(new Recommendation(
                    "loc_pool_1", "Pool Slides",
                    "Water-resistant slides for poolside",
                    "Footwear", null, "Pool",
                    "Based on your pool visit patterns",
                    7
                ));
                recommendations.add(new Recommendation(
                    "loc_pool_2", "Pool Towel",
                    "Large absorbent towel for pool use",
                    "Accessories", null, "Pool",
                    "Recommended for regular pool visitors",
                    6
                ));
                break;
        }
        
        return recommendations;
    }
}

