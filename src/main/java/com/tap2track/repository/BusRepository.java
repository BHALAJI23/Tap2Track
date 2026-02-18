package com.tap2track.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tap2track.Bus;

import java.util.List;

public interface BusRepository extends JpaRepository<Bus, Long> {
    List<Bus> findByIsActiveTrue();
}

