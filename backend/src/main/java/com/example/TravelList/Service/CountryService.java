package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Country;
import com.example.TravelList.Repository.CountryRepository;

@Service
public class CountryService {

	@Autowired
	CountryRepository countryRepository;

	public List<Country> getAllCountries() {
		return countryRepository.findAll();
	}

	public Optional<Country> getCountryById(Long id) {
		return countryRepository.findById(id);
	}

	public Country saveCountry(Country country) {
		return countryRepository.save(country);
	}

	public String deleteCountry(Long id) {
		countryRepository.deleteById(id);
		return "Country deleted successfully";
	}
}
