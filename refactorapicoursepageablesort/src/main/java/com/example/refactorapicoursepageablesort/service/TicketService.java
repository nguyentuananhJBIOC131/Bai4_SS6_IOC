package com.example.refactorapicoursepageablesort.service;

import com.example.refactorapicoursepageablesort.dto.response.TicketSummaryResponse;
import com.example.refactorapicoursepageablesort.repository.ParkingTicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class TicketService {

    @Autowired
    private ParkingTicketRepository parkingTicketRepository;

    public List<TicketSummaryResponse> getTodayTicketsSummary() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        return parkingTicketRepository.findAllTicketsToday(startOfDay, endOfDay);
    }
}