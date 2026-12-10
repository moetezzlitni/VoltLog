package com.voltlog.controller;

import com.voltlog.model.ChargeSession;
import com.voltlog.model.Trip;
import com.voltlog.repository.ChargeSessionRepository;
import com.voltlog.repository.TripRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ExportController {

    private final ChargeSessionRepository chargeRepository;
    private final TripRepository tripRepository;

    public ExportController(ChargeSessionRepository chargeRepository, TripRepository tripRepository) {
        this.chargeRepository = chargeRepository;
        this.tripRepository = tripRepository;
    }

    @GetMapping("/export.csv")
    public ResponseEntity<String> exportCsv() {
        StringBuilder csv = new StringBuilder("type,date,distance_km,energy_kwh,cost,charger,location_or_notes\n");
        List<ChargeSession> charges = chargeRepository.findAllByOrderByDateDesc();
        List<Trip> trips = tripRepository.findAllByOrderByDateDesc();

        for (ChargeSession charge : charges) {
            csv.append("charge,").append(charge.getDate()).append(",,")
                    .append(charge.getKwhAdded()).append(',').append(charge.getCost()).append(',')
                    .append(charge.getChargerType()).append(',').append(escapeCsv(charge.getLocation())).append('\n');
        }
        for (Trip trip : trips) {
            csv.append("trip,").append(trip.getDate()).append(',').append(trip.getDistanceKm()).append(',')
                    .append(trip.getEnergyUsedKwh()).append(",,,").append(escapeCsv(trip.getNotes())).append('\n');
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=voltlog-export.csv")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(csv.toString());
    }

    private String escapeCsv(String value) {
        if (value == null) return "";
        if (startsWithSpreadsheetFormula(value)) {
            value = "'" + value;
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private boolean startsWithSpreadsheetFormula(String value) {
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (Character.isWhitespace(character) || Character.isISOControl(character)) {
                continue;
            }
            return character == '=' || character == '+' || character == '-' || character == '@';
        }
        return false;
    }
}
