package com.fleettrack;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class FleetTrackApplication {
    public static void main(String[] args) {
        SpringApplication.run(FleetTrackApplication.class, args);
    }
}
