package com.fleettrack.service;
import com.fleettrack.dto.CreateVehicleRequest;
import com.fleettrack.dto.VehicleResponse;
import com.fleettrack.entity.DriverEntity;
import com.fleettrack.entity.VehicleEntity;
import com.fleettrack.enums.VehicleStatus;
import com.fleettrack.mapper.VehicleMapper;
import com.fleettrack.repository.DriverRepository;
import com.fleettrack.repository.VehicleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Component
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final DriverRepository driverRepository;

    @CacheEvict(value = "vehicles", allEntries = true)
    public VehicleResponse create(CreateVehicleRequest request) {
        VehicleEntity vehicleEntity = vehicleMapper.toEntity(request);
        VehicleEntity saved = vehicleRepository.save(vehicleEntity);
        return vehicleMapper.toResponse(saved);
    }
    @Cacheable(value = "vehicles")
    public List<VehicleEntity> getAll() {
        System.out.println("DATABASE CALLED");
        return vehicleRepository.findAll();
    }
    public Page<VehicleResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return vehicleRepository.findAll(pageable)
                .map(vehicleMapper::toResponse);
    }
    @CacheEvict(value = "vehicles", allEntries = true)
    public VehicleResponse update(Long id, CreateVehicleRequest request) {
        VehicleEntity vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
        vehicle.setMake(request.getMake());
        vehicle.setModel(request.getModel());
        vehicle.setYear(request.getYear());
        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setStatus(request.getStatus());

        VehicleEntity updated = vehicleRepository.save(vehicle);
        return vehicleMapper.toResponse(updated);
    }
    @CacheEvict(value = "vehicles", allEntries = true)
    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
    @CacheEvict(value = "vehicles", allEntries = true)
    public VehicleEntity assignDriver(Long vehicleId, Long driverId) {
        VehicleEntity vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        DriverEntity driver = driverRepository.findById(Math.toIntExact(driverId))
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        vehicle.setDriver(driver);
        return vehicleRepository.save(vehicle);
    }
    public VehicleEntity search(String licensePlate) {
        System.out.println("SERVICE WORKED");

        return vehicleRepository
                .findByLicensePlateIgnoreCase(licensePlate)
                .orElseThrow(() ->
                        new EntityNotFoundException("Vehicle not found"));
    }
    public VehicleEntity getById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found"));
    }
    public Page<VehicleEntity> getAll(
            String licensePlate,
            String status,
            Integer year,
            int page,
            int size,
            String[] sort
    ) {
        Sort.Direction direction = sort[1].equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));

        if (status != null && year != null) {
            return vehicleRepository.findByStatusAndYear(
                    VehicleStatus.valueOf(status),
                    year,
                    pageable
            );
        }
        if (status != null) {
            return vehicleRepository.findByStatus(
                    VehicleStatus.valueOf(status),
                    pageable
            );
        }
        if (year != null) {
            return vehicleRepository.findByYear(year, pageable);
        }
        return vehicleRepository.findAll(pageable);
    }


}



























