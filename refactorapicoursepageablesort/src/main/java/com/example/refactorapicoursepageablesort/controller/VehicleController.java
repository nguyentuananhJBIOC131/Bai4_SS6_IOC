package com.example.refactorapicoursepageablesort.controller;

import com.example.refactorapicoursepageablesort.dto.response.ApiResponse;
import com.example.refactorapicoursepageablesort.dto.response.PageResponse;
import com.example.refactorapicoursepageablesort.dto.response.VehicleResponse;
import com.example.refactorapicoursepageablesort.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getVehicles(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sortBy", required = false) String sortBy,
            @RequestParam(value = "direction", required = false) String direction,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        PageResponse<VehicleResponse> data = vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);
        ApiResponse<PageResponse<VehicleResponse>> apiResponse = new ApiResponse<>(true, "Vehicles fetched successfully", data);
        return ResponseEntity.ok(apiResponse);
    }
}