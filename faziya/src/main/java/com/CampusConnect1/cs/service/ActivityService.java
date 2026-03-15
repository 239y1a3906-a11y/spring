package com.CampusConnect1.cs.service;

import com.CampusConnect1.cs.model.Activity;
import com.CampusConnect1.cs.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    /**
     * Coordinator posts a new activity under their club.
     * Validates that the coordinatorClubId matches the requested clubId.
     */
    public Activity createActivity(Activity activity, Long clubId, Long coordinatorClubId) {
        if (!coordinatorClubId.equals(clubId)) {
            throw new RuntimeException("Access Denied: Coordinator does not own this club.");
        }
        activity.setClubId(clubId);
        return activityRepository.save(activity);
    }

    /**
     * Student browses all activities for a specific club, sorted by activityDate ascending.
     */
    public List<Activity> getActivitiesByClub(Long clubId) {
        return activityRepository.findByClubIdOrderByActivityDateAsc(clubId);
    }
}