package com.example.TravelList.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Traveler;

public interface TravelerRepository extends JpaRepository<Traveler, Long> {
	List<Traveler> findByDestinationId(Long destinationId);
	List<Traveler> findByTagsId(Long tagId);
}