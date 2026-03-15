package com.CampusConnect1.cs.controller;

import com.CampusConnect1.cs.model.Activity;
import com.CampusConnect1.cs.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    /**
     * POST /api/coordinator/activity?clubId=&coordinatorClubId=
     * Coordinator adds a new activity to their club.
     */
    @PostMapping("/coordinator/activity")
    public ResponseEntity<?> createActivity(
            @RequestBody Activity activity,
            @RequestParam Long clubId,
            @RequestParam Long coordinatorClubId) {
        try {
            Activity saved = activityService.createActivity(activity, clubId, coordinatorClubId);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }

    /**
     * GET /api/student/activities?clubId=
     * Student browses all activities for a specific club.
     */
    @GetMapping("/student/activities")
    public ResponseEntity<List<Activity>> getActivitiesByClub(@RequestParam Long clubId) {
        List<Activity> activities = activityService.getActivitiesByClub(clubId);
        return ResponseEntity.ok(activities);
    }
}