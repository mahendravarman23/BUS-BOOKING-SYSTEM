package com.busbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "buses")
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String busName;
    private String busNumber;
    private String fromCity;
    private String toCity;
    private String departureTime;
    private String arrivalTime;
    private Double price;
    private Integer totalSeats;
}
