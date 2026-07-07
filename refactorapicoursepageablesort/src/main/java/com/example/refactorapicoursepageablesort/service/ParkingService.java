package com.example.refactorapicoursepageablesort.service;

import com.example.refactorapicoursepageablesort.dto.request.TicketRequest;
import com.example.refactorapicoursepageablesort.dto.response.TicketResponse;
import com.example.refactorapicoursepageablesort.entity.ParkingTicket;
import com.example.refactorapicoursepageablesort.entity.Vehicle;
import com.example.refactorapicoursepageablesort.entity.Zone;
import com.example.refactorapicoursepageablesort.repository.ParkingTicketRepository;
import com.example.refactorapicoursepageablesort.repository.VehicleRepository;
import com.example.refactorapicoursepageablesort.repository.ZoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ParkingService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Autowired
    private ParkingTicketRepository parkingTicketRepository;

    @Transactional
    public TicketResponse checkIn(TicketRequest req) {
        Vehicle vehicle = vehicleRepository.findById(req.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
        Zone zone = zoneRepository.findById(req.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found"));

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);
        zoneRepository.save(zone);

        ParkingTicket savedTicket = parkingTicketRepository.save(ticket);
        return new TicketResponse(savedTicket.getId(), vehicle.getLicensePlate(), zone.getName(), savedTicket.getCheckInTime(), savedTicket.getCheckOutTime());
    }

    @Transactional
    public TicketResponse checkOut(Long vehicleId) {
        ParkingTicket ticket = parkingTicketRepository.findFirstByVehicleIdAndCheckOutTimeIsNull(vehicleId)
                .orElseThrow(() -> new RuntimeException("No active ticket found"));

        ticket.setCheckOutTime(LocalDateTime.now());
        Zone zone = ticket.getZone();
        if (zone.getOccupiedSpots() > 0) {
            zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);
            zoneRepository.save(zone);
        }

        ParkingTicket updatedTicket = parkingTicketRepository.save(ticket);
        return new TicketResponse(updatedTicket.getId(), ticket.getVehicle().getLicensePlate(), zone.getName(), updatedTicket.getCheckInTime(), updatedTicket.getCheckOutTime());
    }
}