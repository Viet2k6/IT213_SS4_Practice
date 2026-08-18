package com.example.it213_ss4.repository;

import com.example.it213_ss4.model.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
