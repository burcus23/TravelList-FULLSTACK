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
import com.example.TravelList.Entity.Destination;
import com.example.TravelList.Service.DestinationService;



@CrossOrigin
@RestController
@RequestMapping("/destinations")
public class DestinationController {

	@Autowired
	DestinationService destinationService;

	@GetMapping
	public List<Destination> getAllDestinations() {
		return destinationService.getAllDestinations();
	}

	@GetMapping("/{id}")
	public Optional<Destination> getDestinationById(@PathVariable Long id) {
		return destinationService.getDestinationById(id);
	}

	@GetMapping("/country/{countryId}")
	public List<Destination> getDestinationsByCountryId(@PathVariable Long countryId) {
		return destinationService.getDestinationsByCountryId(countryId);
	}

	@PostMapping
	public Destination saveDestination(@RequestBody Destination destination) {
		return destinationService.saveDestination(destination);
	}

	@DeleteMapping("/{id}")
	public String deleteDestination(@PathVariable Long id) {
		return destinationService.deleteDestination(id);
	}
}