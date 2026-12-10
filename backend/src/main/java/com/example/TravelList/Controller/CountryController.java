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
import com.example.TravelList.Entity.Country;
import com.example.TravelList.Service.CountryService;




@CrossOrigin
@RestController
@RequestMapping("/countries")
public class CountryController {

	@Autowired 
	CountryService countryService;

	@GetMapping
	public List<Country> getAllCountries() {
		return countryService.getAllCountries();
	}

	@GetMapping("/{id}")
	public Optional<Country> getCountryById(@PathVariable Long id) {
		return countryService.getCountryById(id);
	}

	@PostMapping
	public Country saveCountry(@RequestBody Country country) {
		return countryService.saveCountry(country);
	}

	@DeleteMapping("/{id}")
	public String deleteCountry(@PathVariable Long id) {
		return countryService.deleteCountry(id);
	}
}
