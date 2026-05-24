package com.fleettrack.service;
import com.fleettrack.entity.DriverEntity;
import com.fleettrack.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;

    public DriverEntity create(DriverEntity driver) {
        return driverRepository.save(driver);
    }
    public List<DriverEntity> getAll() {
        return driverRepository.findAll();
    }
    public DriverEntity findById(Long id) {
        return driverRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
    }
    public DriverEntity update(Long id, DriverEntity driver) {
        DriverEntity existing = driverRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
        existing.setName(driver.getName());
        existing.setLicenseNumber(driver.getLicenseNumber());
        existing.setPhone(driver.getPhone());
        return driverRepository.save(existing);
    }
    public void delete(Long id) {
        DriverEntity existing = driverRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
        driverRepository.delete(existing);
    }
}


