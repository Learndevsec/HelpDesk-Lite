package com.learndevsec.helpdesklite.controller;

import com.learndevsec.helpdesklite.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private TicketRepository ticketRepository;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("tickets", ticketRepository.findAll());
        return "dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboardAlt(Model model) {
        model.addAttribute("tickets", ticketRepository.findAll());
        return "dashboard";
    }
}