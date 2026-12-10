package com.example.TravelList.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.TravelList.Service.BookingService;



@CrossOrigin
@RestController
@RequestMapping("bookings")
public class BookingController {

	@Autowired
	BookingService bookSer;

	@GetMapping("assign/{activityId}/{travelerId}/{dayNumber}")
	public String assign(@PathVariable Long activityId, @PathVariable Long travelerId, @PathVariable int dayNumber) {
		return bookSer.addBooking(activityId, travelerId, dayNumber);
	}

	@GetMapping("remove/{activityId}/{travelerId}")
	public String remove(@PathVariable Long activityId, @PathVariable Long travelerId) {
		return bookSer.removeBooking(activityId, travelerId);
	}
}