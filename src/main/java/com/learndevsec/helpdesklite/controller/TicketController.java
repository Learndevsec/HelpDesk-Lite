package com.learndevsec.helpdesklite.controller;

import com.learndevsec.helpdesklite.entity.Ticket;
import com.learndevsec.helpdesklite.entity.Priority;
import com.learndevsec.helpdesklite.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository;

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("priorities", Priority.values());
        return "new-ticket";
    }

    @PostMapping("/new")
    public String createTicket(Ticket ticket) {
        ticket.setStatus(com.learndevsec.helpdesklite.entity.Status.OPEN); // Default status
        ticketRepository.save(ticket);
        return "redirect:/";
    }
}