package com.fleettrack.repository;
import com.fleettrack.entity.VehicleEntity;
import com.fleettrack.enums.VehicleStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity,Long> {
    @Query("""
SELECT v FROM VehicleEntity v
WHERE (:licensePlate IS NULL OR v.licensePlate LIKE %:licensePlate%)
AND (:status IS NULL OR v.status = :status)
AND (:year IS NULL OR v.year = :year)
""")
    Page<VehicleEntity> search(
            String licensePlate,
            String status,
            Integer year,
            Pageable pageable
    );
    Page<VehicleEntity> findByStatus(VehicleStatus status, Pageable pageable);
    Page<VehicleEntity> findByYear(Integer year, Pageable pageable);
    Page<VehicleEntity> findByStatusAndYear(VehicleStatus status, Integer year, Pageable pageable);
    Optional<VehicleEntity> findByLicensePlateIgnoreCase(String licensePlate);
}


