package com.example.refactorapicoursepageablesort.repository;

import com.example.refactorapicoursepageablesort.dto.response.TicketSummaryResponse;
import com.example.refactorapicoursepageablesort.entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

     // Hàm Bài 3
     @Query("SELECT pt FROM ParkingTicket pt WHERE pt.vehicle.id = :vehicleId AND pt.checkOutTime IS NULL ORDER BY pt.checkInTime DESC")
     Optional<ParkingTicket> findFirstByVehicleIdAndCheckOutTimeIsNull(@Param("vehicleId") Long vehicleId);

     // Hàm Bài 4
     @Query("SELECT new com.example.refactorapicoursepageablesort.dto.response.TicketSummaryResponse(pt.id, pt.vehicle.licensePlate, pt.zone.name, pt.checkInTime, pt.checkOutTime) " +
             "FROM ParkingTicket pt " +
             "WHERE pt.checkInTime >= :start AND pt.checkInTime <= :end")
     List<TicketSummaryResponse> findAllTicketsToday(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}