package cz.filipfr.moneta.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Ticket {
    private int id;
    private LocalDateTime createdAt;
    private int orderInQueue;
}
