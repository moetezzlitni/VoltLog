package com.voltlog.service;

public record DashboardStats(
        long chargeCount,
        long tripCount,
        double totalKwh,
        double totalCost,
        double totalDistanceKm,
        double averageWhPerKm,
        double averageChargingCostPerKm) {
}
