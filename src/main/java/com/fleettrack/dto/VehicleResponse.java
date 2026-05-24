package com.fleettrack.dto;
import com.fleettrack.enums.VehicleStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponse {
    private String make;
    private String model;
    private Integer year;
    private VehicleStatus status;
    private String licensePlate;

}
