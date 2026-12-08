package com.voltlog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "charge_sessions")
public class ChargeSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate date;

    private String location;

    @NotNull
    @DecimalMin("0.01")
    private Double kwhAdded;

    @NotNull
    @DecimalMin("0.0")
    private Double cost;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ChargerType chargerType;

    @Min(0)
    @Max(100)
    private Integer startSoc;

    @Min(0)
    @Max(100)
    private Integer endSoc;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Double getKwhAdded() { return kwhAdded; }
    public void setKwhAdded(Double kwhAdded) { this.kwhAdded = kwhAdded; }
    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }
    public ChargerType getChargerType() { return chargerType; }
    public void setChargerType(ChargerType chargerType) { this.chargerType = chargerType; }
    public Integer getStartSoc() { return startSoc; }
    public void setStartSoc(Integer startSoc) { this.startSoc = startSoc; }
    public Integer getEndSoc() { return endSoc; }
    public void setEndSoc(Integer endSoc) { this.endSoc = endSoc; }
}
