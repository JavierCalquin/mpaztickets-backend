package com.mpaztickets.tickets.service;

import com.mpaztickets.tickets.model.Ticket;
import com.mpaztickets.tickets.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repo;

    public Ticket crear(Ticket t) {
        t.setId(null);
        if (t.getEstado() == null || t.getEstado().isBlank()) t.setEstado("Pendiente");
        if (t.getPrioridad() == null || t.getPrioridad().isBlank()) t.setPrioridad("Normal");
        if (t.getComentarios() == null) t.setComentarios("");
        if (t.getFechaCreacion() == null || t.getFechaCreacion() == 0)
            t.setFechaCreacion(System.currentTimeMillis());
        return repo.save(t);
    }

    public List<Ticket> listar(String solicitante, String responsable) {
        if (solicitante != null && !solicitante.isBlank()) return repo.findBySolicitante(solicitante);
        if (responsable != null && !responsable.isBlank()) return repo.findByResponsable(responsable);
        return repo.findAll();
    }

    public Ticket obtener(Integer id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket no encontrado"));
    }

    public Ticket actualizar(Integer id, Ticket datos) {
        Ticket t = obtener(id);
        t.setTitulo(datos.getTitulo());
        t.setDescripcion(datos.getDescripcion());
        t.setCategoria(datos.getCategoria());
        t.setUbicacion(datos.getUbicacion());
        t.setEstado(datos.getEstado());
        t.setPrioridad(datos.getPrioridad());
        t.setSolicitante(datos.getSolicitante());
        t.setResponsable(datos.getResponsable());
        t.setComentarios(datos.getComentarios());
        t.setFotoProblema(datos.getFotoProblema());
        return repo.save(t);
    }

    public Ticket asignar(Integer id, String responsable) {
        Ticket t = obtener(id);
        t.setResponsable(responsable);
        t.setEstado("Asignado");
        return repo.save(t);
    }

    public Ticket cambiarEstado(Integer id, String estado, String comentarios) {
        Ticket t = obtener(id);
        t.setEstado(estado);
        if (comentarios != null) t.setComentarios(comentarios);
        return repo.save(t);
    }

    public void eliminar(Integer id) {
        repo.delete(obtener(id));
    }
}