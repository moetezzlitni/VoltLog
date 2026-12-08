package com.voltlog.controller;

import com.voltlog.repository.ChargeSessionRepository;
import com.voltlog.repository.TripRepository;
import com.voltlog.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;
    private final ChargeSessionRepository chargeRepository;
    private final TripRepository tripRepository;

    public DashboardController(DashboardService dashboardService,
                              ChargeSessionRepository chargeRepository,
                              TripRepository tripRepository) {
        this.dashboardService = dashboardService;
        this.chargeRepository = chargeRepository;
        this.tripRepository = tripRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("stats", dashboardService.getStats());
        model.addAttribute("charges", chargeRepository.findAllByOrderByDateDesc());
        model.addAttribute("trips", tripRepository.findAllByOrderByDateDesc());
        return "dashboard";
    }
}
