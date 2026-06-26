package com.busbooking.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long busId;
    private Long userId;
    private Integer seatNumber;
    private String passengerName;
    private String passengerGender;
    private LocalDate bookingDate;
}
