package com.voltlog.controller;

import com.voltlog.model.ChargeSession;
import com.voltlog.model.ChargerType;
import com.voltlog.model.Trip;
import com.voltlog.repository.ChargeSessionRepository;
import com.voltlog.repository.TripRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ExportControllerTest {

    @Test
    void exportsSpreadsheetFormulaLikeTextAsLiteralText() {
        ChargeSessionRepository charges = mock(ChargeSessionRepository.class);
        TripRepository trips = mock(TripRepository.class);

        ChargeSession charge = new ChargeSession();
        charge.setDate(LocalDate.of(2026, 12, 10));
        charge.setKwhAdded(12.5);
        charge.setCost(4.2);
        charge.setChargerType(ChargerType.AC);
        charge.setLocation("  =HYPERLINK(\\"https://example.com\\")");

        Trip trip = new Trip();
        trip.setDate(LocalDate.of(2026, 12, 9));
        trip.setDistanceKm(20.0);
        trip.setEnergyUsedKwh(3.5);
        trip.setNotes("@SUM(1,2)");

        when(charges.findAllByOrderByDateDesc()).thenReturn(List.of(charge));
        when(trips.findAllByOrderByDateDesc()).thenReturn(List.of(trip));

        ResponseEntity<String> response = new ExportController(charges, trips).exportCsv();

        assertEquals(MediaType.parseMediaType("text/csv; charset=UTF-8"), response.getHeaders().getContentType());
        assertTrue(response.getHeaders().getFirst(HttpHeaders.CONTENT_DISPOSITION)
                .contains("attachment; filename=voltlog-export.csv"));
        assertTrue(response.getBody().contains("\\"'  =HYPERLINK(\\"\\"https://example.com\\"\\")\\""));
        assertTrue(response.getBody().contains("\\"'@SUM(1,2)\\""));
    }

    @Test
    void keepsOrdinaryTextAndEscapesQuotesAndCommas() {
        ChargeSessionRepository charges = mock(ChargeSessionRepository.class);
        TripRepository trips = mock(TripRepository.class);

        ChargeSession charge = new ChargeSession();
        charge.setDate(LocalDate.of(2026, 12, 10));
        charge.setKwhAdded(8.0);
        charge.setCost(2.0);
        charge.setChargerType(ChargerType.DC);
        charge.setLocation("Station, \\"Central\\"");

        when(charges.findAllByOrderByDateDesc()).thenReturn(List.of(charge));
        when(trips.findAllByOrderByDateDesc()).thenReturn(List.of());

        String csv = new ExportController(charges, trips).exportCsv().getBody();

        assertTrue(csv.contains("\\"Station, \\"\\"Central\\"\\"\\""));
    }

    @Test
    void neutralizesEverySupportedFormulaPrefixAfterWhitespaceAndControls() {
        ChargeSessionRepository charges = mock(ChargeSessionRepository.class);
        TripRepository trips = mock(TripRepository.class);

        ChargeSession charge = new ChargeSession();
        charge.setDate(LocalDate.of(2026, 12, 12));
        charge.setKwhAdded(1.0);
        charge.setCost(1.0);
        charge.setChargerType(ChargerType.AC);
        charge.setLocation("+SUM(1,2)");

        Trip trip = new Trip();
        trip.setDate(LocalDate.of(2026, 12, 12));
        trip.setDistanceKm(1.0);
        trip.setEnergyUsedKwh(1.0);
        trip.setNotes("\\t-1+2");

        Trip multilineTrip = new Trip();
        multilineTrip.setDate(LocalDate.of(2026, 12, 11));
        multilineTrip.setDistanceKm(2.0);
        multilineTrip.setEnergyUsedKwh(0.5);
        multilineTrip.setNotes("\\r\\n@SUM(1,2)");

        when(charges.findAllByOrderByDateDesc()).thenReturn(List.of(charge));
        when(trips.findAllByOrderByDateDesc()).thenReturn(List.of(trip, multilineTrip));

        String csv = new ExportController(charges, trips).exportCsv().getBody();

        assertTrue(csv.contains("\\"'+SUM(1,2)\\""));
        assertTrue(csv.contains("\\"'\\t-1+2\\""));
        assertTrue(csv.contains("\\"'\\r\\n@SUM(1,2)\\""));
    }

}
