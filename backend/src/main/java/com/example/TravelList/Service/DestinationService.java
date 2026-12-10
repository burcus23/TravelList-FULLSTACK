package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Destination;
import com.example.TravelList.Repository.DestinationRepository;

@Service
public class DestinationService {

	@Autowired
	DestinationRepository destinationRepository;

	public List<Destination> getAllDestinations() {
		return destinationRepository.findAll();
	}

	public Optional<Destination> getDestinationById(Long id) {
		return destinationRepository.findById(id);
	}

	public List<Destination> getDestinationsByCountryId(Long countryId) {
		return destinationRepository.findByCountryId(countryId);
	}

	public Destination saveDestination(Destination destination) {
		return destinationRepository.save(destination);
	}

	public String deleteDestination(Long id) {
		destinationRepository.deleteById(id);
		return "Destination deleted successfully";
	}
}
