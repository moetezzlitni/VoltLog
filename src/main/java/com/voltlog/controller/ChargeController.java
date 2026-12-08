package com.voltlog.controller;

import com.voltlog.model.ChargeSession;
import com.voltlog.model.ChargerType;
import com.voltlog.repository.ChargeSessionRepository;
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
@RequestMapping("/charges")
public class ChargeController {

    private final ChargeSessionRepository chargeRepository;

    public ChargeController(ChargeSessionRepository chargeRepository) {
        this.chargeRepository = chargeRepository;
    }

    @GetMapping("/new")
    public String newCharge(Model model) {
        if (!model.containsAttribute("charge")) {
            ChargeSession charge = new ChargeSession();
            charge.setDate(LocalDate.now());
            model.addAttribute("charge", charge);
        }
        model.addAttribute("chargerTypes", ChargerType.values());
        return "charge-form";
    }

    @PostMapping
    public String saveCharge(@Valid @ModelAttribute("charge") ChargeSession charge,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("chargerTypes", ChargerType.values());
            return "charge-form";
        }
        chargeRepository.save(charge);
        redirectAttributes.addFlashAttribute("message", "Charge session saved.");
        return "redirect:/";
    }
}
