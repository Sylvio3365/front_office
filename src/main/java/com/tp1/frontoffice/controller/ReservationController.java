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
                backofficeUrl += "?date1=" + date1 + "&date2=" + date2;
            }
            
            Map<String, Object> response = restTemplate.getForObject(backofficeUrl, Map.class);
            
            // Récupérer les données
            List<LinkedHashMap<String, String>> reservations = 
                (List<LinkedHashMap<String, String>>) response.get("reservations");
            
            // Extraire les colonnes depuis les clés du premier enregistrement
            String[] columns = null;
            if (reservations != null && !reservations.isEmpty()) {
                columns = reservations.get(0).keySet().toArray(new String[0]);
            }
            
            model.addAttribute("columns", columns);
            model.addAttribute("data", reservations);
            model.addAttribute("date1", date1);
            model.addAttribute("date2", date2);
            model.addAttribute("success", true);
        } catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("error", "Erreur lors de la récupération des réservations: " + e.getMessage());
        }
        
        return "reservations";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/reservations";
    }
}

