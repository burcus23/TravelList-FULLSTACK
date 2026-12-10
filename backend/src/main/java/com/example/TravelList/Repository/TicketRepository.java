package com.example.TravelList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

}
