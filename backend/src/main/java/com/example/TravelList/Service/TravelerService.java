package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Traveler;
import com.example.TravelList.Repository.TravelerRepository;

@Service
public class TravelerService {

	@Autowired
	TravelerRepository travelerRepository;

	public List<Traveler> getAllTravelers() {
		return travelerRepository.findAll();
	}

	public Optional<Traveler> getTravelerById(Long id) {
		return travelerRepository.findById(id);
	}

	public List<Traveler> getTravelersByDestinationId(Long destinationId) {
		return travelerRepository.findByDestinationId(destinationId);
	}

	public Traveler saveTraveler(Traveler traveler) {
		return travelerRepository.save(traveler);
	}

	public String deleteTraveler(Long id) {
		travelerRepository.deleteById(id);
		return "Traveler deleted successfully";
	}
}
