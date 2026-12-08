package com.voltlog.service;

import com.voltlog.model.ChargeSession;
import com.voltlog.model.Trip;
import com.voltlog.repository.ChargeSessionRepository;
import com.voltlog.repository.TripRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class DashboardServiceTest {

    @Test
    void calculatesSummaryFromRecordedRows() {
        ChargeSessionRepository charges = mock(ChargeSessionRepository.class);
        TripRepository trips = mock(TripRepository.class);

        ChargeSession charge = new ChargeSession();
        charge.setKwhAdded(40.0);
        charge.setCost(12.0);
        Trip trip = new Trip();
        trip.setDistanceKm(200.0);
        trip.setEnergyUsedKwh(30.0);

        when(charges.findAll()).thenReturn(List.of(charge));
        when(trips.findAll()).thenReturn(List.of(trip));

        DashboardStats stats = new DashboardService(charges, trips).getStats();

        assertEquals(1, stats.chargeCount());
        assertEquals(1, stats.tripCount());
        assertEquals(40.0, stats.totalKwh());
        assertEquals(12.0, stats.totalCost());
        assertEquals(200.0, stats.totalDistanceKm());
        assertEquals(150.0, stats.averageWhPerKm());
        assertEquals(0.06, stats.averageChargingCostPerKm(), 0.0001);
    }

    @Test
    void returnsZeroAveragesWhenThereAreNoTrips() {
        ChargeSessionRepository charges = mock(ChargeSessionRepository.class);
        TripRepository trips = mock(TripRepository.class);
        when(charges.findAll()).thenReturn(List.of());
        when(trips.findAll()).thenReturn(List.of());

        DashboardStats stats = new DashboardService(charges, trips).getStats();

        assertEquals(0.0, stats.averageWhPerKm());
        assertEquals(0.0, stats.averageChargingCostPerKm());
    }
}
