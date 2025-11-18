package cz.filipfr.moneta.controller;

import cz.filipfr.moneta.dto.TicketResponse;
import cz.filipfr.moneta.mapper.TicketMapper;
import cz.filipfr.moneta.model.Ticket;
import cz.filipfr.moneta.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@AllArgsConstructor
public class TicketController {

    private final TicketService ticketService;

   @PostMapping
    public TicketResponse generateNewTicket() {
        Ticket ticket = ticketService.generateTicket();
        return TicketMapper.toResponse(ticket);
    }
    @GetMapping("/current")
    public TicketResponse getCurrentTicket() {
        Ticket ticket = ticketService.getCurrentTicket();
        return TicketMapper.toResponse(ticket);
    }

   @DeleteMapping("/last")
    public void deleteLastTicket() {
        ticketService.deleteLastTicket();
    }
  @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets()
                .stream()
                .map(TicketMapper::toResponse)
                .toList();
    }
}
