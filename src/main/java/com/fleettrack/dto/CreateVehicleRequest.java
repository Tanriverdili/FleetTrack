package com.fleettrack.dto;
import com.fleettrack.enums.VehicleStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateVehicleRequest {
    @NotBlank(message = "Make cannot be empty")
    private String make;

    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotNull(message = "Year is required")
    @Min(value = 1990, message = "Year is too old")
    private Integer year;

    @NotBlank(message = "License plate is required")
    private String licensePlate;

    @NotNull
    private VehicleStatus status;
}
