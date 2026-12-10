package com.example.TravelList.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Destination;

public interface DestinationRepository extends JpaRepository<Destination, Long> {
	List<Destination> findByCountryId(Long countryId);
}