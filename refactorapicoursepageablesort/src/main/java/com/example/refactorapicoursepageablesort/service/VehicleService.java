package com.example.refactorapicoursepageablesort.service;

import com.example.refactorapicoursepageablesort.dto.response.PageResponse;
import com.example.refactorapicoursepageablesort.dto.response.VehicleResponse;
import com.example.refactorapicoursepageablesort.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public PageResponse<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword) {
        if (page < 0) {
            page = 0;
        }

        Pageable pageable;
        if (sortBy == null || sortBy.trim().isEmpty() || direction == null || direction.trim().isEmpty()) {
            pageable = PageRequest.of(page, size, Sort.unsorted());
        } else {
            Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
            pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        }

        Page<VehicleResponse> vehiclePage = vehicleRepository.findAllByKeyword(keyword, pageable);

        PageResponse<VehicleResponse> pageResponse = new PageResponse<>();
        pageResponse.setItems(vehiclePage.getContent());
        pageResponse.setPage(vehiclePage.getNumber());
        pageResponse.setSize(vehiclePage.getSize());
        pageResponse.setTotalItems(vehiclePage.getTotalElements());
        pageResponse.setTotalPages(vehiclePage.getTotalPages());
        pageResponse.setLast(vehiclePage.isLast());

        return pageResponse;
    }
}