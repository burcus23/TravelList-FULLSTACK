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
import com.example.TravelList.Entity.Ticket;
import com.example.TravelList.Service.TicketService;




@CrossOrigin
@RestController
@RequestMapping("/tickets")
public class TicketController {

	@Autowired
	TicketService ticketService;

	@GetMapping
	public List<Ticket> getAllTickets() {
		return ticketService.getAllTickets();
	}

	@GetMapping("/{id}")
	public Optional<Ticket> getTicketById(@PathVariable Long id) {
		return ticketService.getTicketById(id);
	}

	@PostMapping
	public Ticket saveTicket(@RequestBody Ticket ticket) {
		return ticketService.saveTicket(ticket);
	}

	@DeleteMapping("/{id}")
	public String deleteTicket(@PathVariable Long id) {
		return ticketService.deleteTicket(id);
	}
}
