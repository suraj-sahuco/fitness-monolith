package com.project.fitness.service;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {
private final UserRepository userRepository;
private final ActivityRepository activityRepository;
private final RecommendationRepository recommendationRepository;

    public RecommendationService(UserRepository userRepository, ActivityRepository activityRepository ,RecommendationRepository recommendationRepository) {
        this.userRepository = userRepository;
        this.activityRepository = activityRepository;
        this.recommendationRepository=recommendationRepository;
    }

    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user=userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("User Not Found: "+ request.getUserId()));
        Activity activity= activityRepository.findById(request.getActivityId())
                .orElseThrow(()->new RuntimeException("Activity Not Found:"+ request.getActivityId()));
//        Recommendation recommendation=Recommendation.builder()
//                .user(user)
//                .activity(activity)
//                .improvements(request.getImprovements())
//                .suggestions(request.getSuggestions())
//                .safety(request.getSafety())
//                .build();
//        return recommendationRepository.save(recommendation);
        // Step 3: Recommendation object manually create karo (builder hataya)
        Recommendation recommendation = new Recommendation();

        // Step 4: Setter methods se values set karo
        recommendation.setUser(user); // user set kar rahe hain
        recommendation.setActivity(activity); // activity set kar rahe hain
        recommendation.setImprovements(request.getImprovements()); // improvements set
        recommendation.setSuggestions(request.getSuggestions()); // suggestions set
        recommendation.setSafety(request.getSafety()); // safety set

        // Step 5: DB me save karo aur return karo
        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getUserRecommendation(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
