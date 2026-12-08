package com.voltlog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate date;

    @NotNull
    @DecimalMin("0.01")
    private Double distanceKm;

    @NotNull
    @DecimalMin("0.0")
    private Double energyUsedKwh;

    private String notes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Double distanceKm) { this.distanceKm = distanceKm; }
    public Double getEnergyUsedKwh() { return energyUsedKwh; }
    public void setEnergyUsedKwh(Double energyUsedKwh) { this.energyUsedKwh = energyUsedKwh; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
