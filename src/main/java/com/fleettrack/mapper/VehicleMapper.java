package com.fleettrack.mapper;
import com.fleettrack.dto.CreateVehicleRequest;
import com.fleettrack.dto.VehicleResponse;
import com.fleettrack.entity.VehicleEntity;
import com.fleettrack.enums.VehicleStatus;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface VehicleMapper {
    default VehicleEntity toEntity(CreateVehicleRequest r) {
        VehicleEntity v = new VehicleEntity();
        v.setMake(r.getMake());
        v.setModel(r.getModel());
        v.setYear(r.getYear());
        v.setLicensePlate(r.getLicensePlate());
        v.setStatus(r.getStatus());
        return v;
    }
    default VehicleResponse toResponse(VehicleEntity v) {
        VehicleResponse r = new VehicleResponse();
        r.setMake(v.getMake());
        r.setModel(v.getModel());
        r.setYear(v.getYear());
        r.setStatus(VehicleStatus.valueOf(v.getStatus().name()));
        r.setLicensePlate(v.getLicensePlate());
        return r;
    }
}





