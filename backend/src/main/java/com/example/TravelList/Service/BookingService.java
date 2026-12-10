package com.example.TravelList.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Booking;
import com.example.TravelList.Repository.ActivityRepository;
import com.example.TravelList.Repository.BookingRepository;
import com.example.TravelList.Repository.TravelerRepository;

@Service
public class BookingService {

	@Autowired
	TravelerRepository traRep;

	@Autowired
	ActivityRepository actRep;

	@Autowired
	BookingRepository bookRep;

	public String addBooking(Long activityId, Long travelerId, int dayNumber) {
		Booking b = new Booking();
		b.setActivity(actRep.findById(activityId).get());
		b.setTraveler(traRep.findById(travelerId).get());
		b.setDayNumber(dayNumber);

		bookRep.save(b);
		return "Booking added!";
	}

	public String removeBooking(Long activityId, Long travelerId) {
		Booking b = bookRep.findAll().stream()
				.filter(r -> r.getActivity().getId() == activityId && r.getTraveler().getId() == travelerId)
				.findFirst()
				.get();
		bookRep.delete(b);
		return "Booking removed!";
	}
}
