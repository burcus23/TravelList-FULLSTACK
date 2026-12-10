
package com.example.TravelList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Activity;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
}