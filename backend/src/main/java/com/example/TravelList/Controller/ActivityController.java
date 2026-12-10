package com.example.TravelList.Controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.TravelList.Entity.Activity;
import com.example.TravelList.Service.ActivityService;



@CrossOrigin
@RestController
@RequestMapping("activities")
public class ActivityController {

	@Autowired
	ActivityService actSer;

	@GetMapping
	public List<Activity> getAll() {
		return actSer.getActivities();
	}

	@GetMapping("{id}")
	public Optional<Activity> getActivity(@PathVariable Long id) {
		return actSer.getActivity(id);
	}

	@PostMapping
	public String save(@RequestBody Activity a) {
		return actSer.saveActivity(a);
	}

	@DeleteMapping("{id}")
	public String delete(@PathVariable Long id) {
		return actSer.deleteActivity(id);
	}
}
