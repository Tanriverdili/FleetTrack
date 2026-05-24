package com.fleettrack.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Data
@Entity
@Getter
@Setter
@Table(name = "drivers")
@AllArgsConstructor
@NoArgsConstructor
public class DriverEntity {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String name;
   private String licenseNumber;
   private String phone;
    @OneToMany(mappedBy = "driver")
    @JsonIgnore
    private List<VehicleEntity> vehicles;

}
