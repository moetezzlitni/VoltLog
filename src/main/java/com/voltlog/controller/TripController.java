package com.voltlog.controller;

import com.voltlog.model.Trip;
import com.voltlog.repository.TripRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/trips")
public class TripController {

    private final TripRepository tripRepository;

    public TripController(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    @GetMapping("/new")
    public String newTrip(Model model) {
        if (!model.containsAttribute("trip")) {
            Trip trip = new Trip();
            trip.setDate(LocalDate.now());
            model.addAttribute("trip", trip);
        }
        return "trip-form";
    }

    @PostMapping
    public String saveTrip(@Valid @ModelAttribute("trip") Trip trip,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "trip-form";
        }
        tripRepository.save(trip);
        redirectAttributes.addFlashAttribute("message", "Trip saved.");
        return "redirect:/";
    }
}
