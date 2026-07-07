package com.example.refactorapicoursepageablesort.controller;

import com.example.refactorapicoursepageablesort.dto.request.TicketRequest;
import com.example.refactorapicoursepageablesort.dto.response.ApiResponse;
import com.example.refactorapicoursepageablesort.dto.response.TicketResponse;
import com.example.refactorapicoursepageablesort.dto.response.TicketSummaryResponse;
import com.example.refactorapicoursepageablesort.service.ParkingService;
import com.example.refactorapicoursepageablesort.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    @Autowired
    private TicketService ticketService;

    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(@RequestBody TicketRequest request) {
        TicketResponse data = parkingService.checkIn(request);
        ApiResponse<TicketResponse> apiResponse = new ApiResponse<>(true, "Checked in successfully", data);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(@PathVariable("vehicleId") Long vehicleId) {
        TicketResponse data = parkingService.checkOut(vehicleId);
        ApiResponse<TicketResponse> apiResponse = new ApiResponse<>(true, "Checked out successfully", data);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> getTodayTicketsSummary() {
        List<TicketSummaryResponse> data = ticketService.getTodayTicketsSummary();
        ApiResponse<List<TicketSummaryResponse>> apiResponse = new ApiResponse<>(true, "Vehicles fetched successfully", data);
        return ResponseEntity.ok(apiResponse);
    }
}