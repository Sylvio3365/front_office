package com.tp1.frontoffice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ReservationController {

    private final RestTemplate restTemplate;

    public ReservationController() {
        this.restTemplate = new RestTemplate();
    }

    @GetMapping("/reservations")
    public String getReservations(
            @RequestParam(name = "date1", required = false) String date1,
            @RequestParam(name = "date2", required = false) String date2,
            Model model) {
        try {
            // Construire l'URL avec les paramètres de filtre
            String backofficeUrl = "http://localhost:8181/tp1_back_office/reservations";

            if (date1 != null && !date1.isEmpty() && date2 != null && !date2.isEmpty()) {
                // Formater les dates pour correspondre au format attendu par le back-end
                backofficeUrl += "?date1=" + date1 + "&date2=" + date2;
            }

            Map<String, Object> response = restTemplate.getForObject(backofficeUrl, Map.class);

            System.out.println(response);
            // Vérifier si la réponse est réussie
            Boolean success = (Boolean) response.get("success");

            if (success != null && success) {
                // Récupérer le data object
                Map<String, Object> data = (Map<String, Object>) response.get("data");

                // Récupérer les réservations depuis data.reservations
                List<LinkedHashMap<String, Object>> reservations = (List<LinkedHashMap<String, Object>>) data
                        .get("reservations");

                model.addAttribute("reservations", reservations);
                model.addAttribute("success", true);
            } else {
                model.addAttribute("success", false);
                model.addAttribute("error", "Erreur lors de la récupération des réservations");
            }

            model.addAttribute("date1", date1);
            model.addAttribute("date2", date2);

        } catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("error", "Erreur lors de la récupération des réservations: " + e.getMessage());
            e.printStackTrace();
        }

        return "reservations";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/reservations";
    }
}