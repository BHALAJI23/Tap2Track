package com.tap2track.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tap2track.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
    Location findTopByBusIdOrderByTimestampDesc(Long busId);
}
