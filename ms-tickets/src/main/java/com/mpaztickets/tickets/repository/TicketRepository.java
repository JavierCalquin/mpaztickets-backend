package com.mpaztickets.tickets.repository;

import com.mpaztickets.tickets.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    List<Ticket> findBySolicitante(String solicitante);
    List<Ticket> findByResponsable(String responsable);
}