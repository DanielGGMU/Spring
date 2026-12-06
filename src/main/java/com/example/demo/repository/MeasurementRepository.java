package com.example.demo.repository;

import com.example.demo.weather.Measurement;
import com.example.demo.weather.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(path = "measurements")
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {

    // Wyszukiwanie danych pogodowych od podanej daty i dla lokalizacji (stronicowane)
    Page<Measurement> findByDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @Param("location") Location location,
            Pageable pageable
    );
}
