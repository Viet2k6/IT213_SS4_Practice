package com.example.it213_ss4.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name="bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String customerName;
    private Integer numberOfPeople;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private double budget;
    private LocalDateTime createdDate;

}
