package cz.filipfr.moneta.mapper;

import cz.filipfr.moneta.dto.TicketResponse;
import cz.filipfr.moneta.model.Ticket;

public class TicketMapper {

    // model -> DTO
    public static TicketResponse toResponse(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .createdAt(ticket.getCreatedAt())
                .orderInQueue(ticket.getOrderInQueue())
                .build();
    }

    // DTO -> model (pro tento úkol nepotřebujeme, ale je pro úplnost)
    public static Ticket toModel(TicketResponse response) {
        return Ticket.builder()
                .id(response.getId())
                .createdAt(response.getCreatedAt())
                .orderInQueue(response.getOrderInQueue())
                .build();
    }
}
