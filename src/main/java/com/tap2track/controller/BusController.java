package com.tap2track.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.tap2track.Bus;
import com.tap2track.repository.BusRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class BusController {

    @Autowired
    private BusRepository busRepository;

    // Get all buses
    @GetMapping("/buses")
    public List<Bus> getBuses(){
        return busRepository.findAll();
    }

    // Start Trip
    @PostMapping("/start-trip/{id}")
    public void startTrip(@PathVariable Long id){
        Bus bus = busRepository.findById(id).get();
        bus.setIsActive(true);
        busRepository.save(bus);
    }

    // End Trip
    @PostMapping("/end-trip/{id}")
    public void endTrip(@PathVariable Long id){
        Bus bus = busRepository.findById(id).get();
        bus.setIsActive(false);
        busRepository.save(bus);
    }

    // Get Active Buses
    @GetMapping("/active-buses")
    public List<Bus> getActiveBuses(){
        return busRepository.findByIsActiveTrue();
    }
}
