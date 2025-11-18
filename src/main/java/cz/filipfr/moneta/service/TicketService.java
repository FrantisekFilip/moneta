package cz.filipfr.moneta.service;

import cz.filipfr.moneta.model.Ticket;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class TicketService {

    private final LinkedList<Ticket> tickets = new LinkedList<>();
    private int nextId = 1000;
    public Ticket generateTicket() {
        Ticket ticket = Ticket.builder()
                .id(nextId++)
                .createdAt(LocalDateTime.now())
                .orderInQueue(tickets.size())
                .build();

        tickets.addLast(ticket);
        return ticket;
    }
    public Ticket getCurrentTicket() {
        if (tickets.isEmpty()) {
            throw new IllegalStateException("Žádné aktivní tickety.");
        }
        return tickets.getFirst();
    }

    public void deleteLastTicket() {
        if (!tickets.isEmpty()) {
            tickets.removeFirst();
        }
    }

    public List<Ticket> getAllTickets() {
        return List.copyOf(tickets);
    }
}
