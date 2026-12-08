package com.voltlog.service;

import com.voltlog.model.ChargeSession;
import com.voltlog.model.Trip;
import com.voltlog.repository.ChargeSessionRepository;
import com.voltlog.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final ChargeSessionRepository chargeRepository;
    private final TripRepository tripRepository;

    public DashboardService(ChargeSessionRepository chargeRepository, TripRepository tripRepository) {
        this.chargeRepository = chargeRepository;
        this.tripRepository = tripRepository;
    }

    public DashboardStats getStats() {
        List<ChargeSession> charges = chargeRepository.findAll();
        List<Trip> trips = tripRepository.findAll();

        double totalKwh = charges.stream().mapToDouble(ChargeSession::getKwhAdded).sum();
        double totalCost = charges.stream().mapToDouble(ChargeSession::getCost).sum();
        double totalDistanceKm = trips.stream().mapToDouble(Trip::getDistanceKm).sum();
        double energyUsedKwh = trips.stream().mapToDouble(Trip::getEnergyUsedKwh).sum();

        double averageWhPerKm = totalDistanceKm == 0 ? 0 : energyUsedKwh * 1000 / totalDistanceKm;
        double averageChargingCostPerKm = totalDistanceKm == 0 ? 0 : totalCost / totalDistanceKm;

        return new DashboardStats(charges.size(), trips.size(), totalKwh, totalCost,
                totalDistanceKm, averageWhPerKm, averageChargingCostPerKm);
    }
}
