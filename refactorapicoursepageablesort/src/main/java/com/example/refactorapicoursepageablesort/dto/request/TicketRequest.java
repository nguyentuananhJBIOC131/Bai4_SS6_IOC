package com.example.refactorapicoursepageablesort.dto.request;

public class TicketRequest {
    private Long vehicleId;
    private Long zoneId;

    public TicketRequest() {
    }

    public TicketRequest(Long vehicleId, Long zoneId) {
        this.vehicleId = vehicleId;
        this.zoneId = zoneId;
    }

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }
}