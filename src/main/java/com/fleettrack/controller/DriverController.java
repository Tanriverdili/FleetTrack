package com.fleettrack.controller;
import com.fleettrack.entity.DriverEntity;
import com.fleettrack.service.DriverService;
import com.fleettrack.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
public class DriverController {
    private final DriverService driverService;
    private final VehicleService vehicleService;

    @PostMapping
    public DriverEntity create(@RequestBody DriverEntity driver) {
        return driverService.create(driver);
    }
    @GetMapping
    public List<DriverEntity> getAll() {
        List<DriverEntity> drivers = driverService.getAll();
        System.out.println("DRIVERS = " + drivers);
        return drivers;
    }
    @GetMapping("/{id}")
    public DriverEntity getById(@PathVariable Long id) {
        return driverService.findById(id);
    }
    @PutMapping("/{id}")
    public DriverEntity update(@PathVariable Long id, @RequestBody DriverEntity driver) {
        return driverService.update(id, driver);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        driverService.delete(id);
    }
}



