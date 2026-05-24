package com.fleettrack.controller;
import com.fleettrack.dto.CreateVehicleRequest;
import com.fleettrack.dto.VehicleResponse;
import com.fleettrack.entity.VehicleEntity;
import com.fleettrack.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicle API", description = "Vehicle management endpoints")
public class VehicleController {
    private final VehicleService vehicleService;

    @PostMapping
    public VehicleResponse create(@RequestBody @Valid CreateVehicleRequest request) {
        return vehicleService.create(request);
    }
    @PutMapping("/{id}")
    public VehicleResponse update(
            @PathVariable Long id,
            @RequestBody CreateVehicleRequest request
    ) {
        return vehicleService.update(id, request);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehicleService.delete(id);
    }
    @PutMapping("/{vehicleId}/assign-driver/{driverId}")
    public VehicleEntity assignDriver(
            @PathVariable Long vehicleId,
            @PathVariable Long driverId
    ) {
        return vehicleService.assignDriver(vehicleId, driverId);
    }
    @GetMapping("/{id}")
    public VehicleEntity getById(@PathVariable Long id) {
        return vehicleService.getById(id);
    }
    @GetMapping
    @Operation(summary = "Get all vehicles")
    public Page<VehicleEntity> getAll(
            @RequestParam(required = false) String licensePlate,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Integer year,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort
    ) {
        return vehicleService.getAll(licensePlate,status, year, page, size, sort);

    }
    @GetMapping("/all")
    public List<VehicleEntity> getAllVehicles() {
        return vehicleService.getAll();
    }
    @GetMapping("/search")
    public VehicleEntity search(
            @RequestParam String licensePlate
    ) {
        System.out.println("SEARCH ENDPOINT WORKED");
        System.out.println("PLATE = " + licensePlate);
        return vehicleService.search(licensePlate);
    }
}





