package com.tap2track.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;
import com.tap2track.repository.LocationRepository;
import com.tap2track.Location;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class LocationController {

    @Autowired
    private LocationRepository locationRepository;

    @PostMapping("/update-location")
    public String updateLocation(@RequestBody Location location) {
        location.setTimestamp(LocalDateTime.now());
        locationRepository.save(location);
        return "Updated";
    }

    @GetMapping("/get-location/{busId}")
    public Location getLocation(@PathVariable Long busId) {
        return locationRepository.findTopByBusIdOrderByTimestampDesc(busId);
    }
}
