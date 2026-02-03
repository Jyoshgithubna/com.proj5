package com.projectoperations.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectoperations.entity.Location;
import com.projectoperations.entity.LocationType;

public interface LocationRepository  extends JpaRepository<Location, Long> {

    Optional<Location> findByTypeAndCode(LocationType type, String code);
    
}
