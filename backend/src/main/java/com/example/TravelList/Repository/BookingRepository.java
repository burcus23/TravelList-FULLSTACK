package com.example.TravelList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelList.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}