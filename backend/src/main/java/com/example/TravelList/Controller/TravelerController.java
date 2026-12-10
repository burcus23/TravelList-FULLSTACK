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
import com.example.TravelList.Entity.Traveler;
import com.example.TravelList.Service.TravelerService;



@CrossOrigin
@RestController
@RequestMapping("/travelers")

public class TravelerController {

	@Autowired
	TravelerService travelerService;

	@GetMapping
	public List<Traveler> getAllTravelers() {
		return travelerService.getAllTravelers();
	}

	@GetMapping("/{id}")
	public Optional<Traveler> getTravelerById(@PathVariable Long id) {
		return travelerService.getTravelerById(id);
	}

	@GetMapping("/destination/{destinationId}")
	public List<Traveler> getTravelersByDestinationId(@PathVariable Long destinationId) {
		return travelerService.getTravelersByDestinationId(destinationId);
	}

	@PostMapping
	public Traveler saveTraveler(@RequestBody Traveler traveler) {
		return travelerService.saveTraveler(traveler);
	}

	@DeleteMapping("/{id}")
	public String deleteTraveler(@PathVariable Long id) {
		return travelerService.deleteTraveler(id);
	}
}