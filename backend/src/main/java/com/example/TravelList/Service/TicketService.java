package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Ticket;
import com.example.TravelList.Repository.TicketRepository;

@Service
public class TicketService {

	@Autowired
	TicketRepository ticketRepository;

	public List<Ticket> getAllTickets() {
		return ticketRepository.findAll();
	}

	public Optional<Ticket> getTicketById(Long id) {
		return ticketRepository.findById(id);
	}

	public Ticket saveTicket(Ticket ticket) {
		return ticketRepository.save(ticket);
	}

	public String deleteTicket(Long id) {
		ticketRepository.deleteById(id);
		return "Ticket deleted successfully";
	}
}
