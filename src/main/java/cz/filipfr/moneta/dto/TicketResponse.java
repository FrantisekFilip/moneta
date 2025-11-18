package cz.filipfr.moneta.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TicketResponse {
    private int id;
    private LocalDateTime createdAt;
    private int orderInQueue;
}
