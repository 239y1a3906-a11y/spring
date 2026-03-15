package com.CampusConnect1.cs.repository;

import com.CampusConnect1.cs.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    // Fetch all activities for a club sorted by activityDate ascending
    List<Activity> findByClubIdOrderByActivityDateAsc(Long clubId);
}