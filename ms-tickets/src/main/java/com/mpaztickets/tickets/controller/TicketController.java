package com.mpaztickets.tickets.controller;

import com.mpaztickets.tickets.model.Ticket;
import com.mpaztickets.tickets.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket crear(@Valid @RequestBody Ticket t) {
        return service.crear(t);
    }

    @GetMapping
    public List<Ticket> listar(@RequestParam(required = false) String solicitante,
                               @RequestParam(required = false) String responsable) {
        return service.listar(solicitante, responsable);
    }

    @GetMapping("/{id}")
    public Ticket obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public Ticket actualizar(@PathVariable Integer id, @RequestBody Ticket t) {
        return service.actualizar(id, t);
    }

    @PutMapping("/{id}/asignar")
    public Ticket asignar(@PathVariable Integer id, @RequestBody AsignarRequest r) {
        return service.asignar(id, r.responsable());
    }

    @PutMapping("/{id}/estado")
    public Ticket cambiarEstado(@PathVariable Integer id, @RequestBody EstadoRequest r) {
        return service.cambiarEstado(id, r.estado(), r.comentarios());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}