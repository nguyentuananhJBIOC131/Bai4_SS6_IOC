package com.example.refactorapicoursepageablesort.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "zones")
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int capacity;

    @Column(name = "occupied_spots", nullable = false)
    private int occupiedSpots;

    @OneToMany(mappedBy = "zone", cascade = CascadeType.ALL)
    private List<ParkingTicket> parkingTickets;

    public Zone() {
    }

    public Zone(Long id, String name, int capacity, int occupiedSpots) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.occupiedSpots = occupiedSpots;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getOccupiedSpots() { return occupiedSpots; }
    public void setOccupiedSpots(int occupiedSpots) { this.occupiedSpots = occupiedSpots; }
    public List<ParkingTicket> getParkingTickets() { return parkingTickets; }
    public void setParkingTickets(List<ParkingTicket> parkingTickets) { this.parkingTickets = parkingTickets; }
}