package com.example.TravelList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Country;

public interface CountryRepository extends JpaRepository<Country, Long> {

}