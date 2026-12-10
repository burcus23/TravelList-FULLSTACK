package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Activity;
import com.example.TravelList.Repository.ActivityRepository;

@Service
public class ActivityService {

	@Autowired
	ActivityRepository actRep;

	public List<Activity> getActivities() {
		return actRep.findAll();
	}

	public Optional<Activity> getActivity(Long id) {
		return actRep.findById(id);
	}

	public String saveActivity(Activity a) {
		actRep.save(a);
		return "Activity Saved!";
	}

	public String deleteActivity(Long id) {
		actRep.deleteById(id);
		return "Activity deleted!";
	}
}
