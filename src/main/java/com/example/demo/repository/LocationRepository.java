package com.example.demo.repository;


import com.example.demo.weather.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    // Wyszukiwanie lokalizacji wg kraju ze stronicowaniem
    Page<Location> findByCountry(@Param("country") String country, Pageable pageable);

    // Znajdowanie pojedynczej lokalizacji wg nazwy miasta
    Optional<Location> findByCity(@Param("city") String city);
}