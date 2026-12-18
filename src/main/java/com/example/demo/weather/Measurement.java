package com.example.demo.weather;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Measurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private Double temperature;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Measurement() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
