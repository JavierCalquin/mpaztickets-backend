package com.mpaztickets.tickets.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String titulo;

    @NotBlank
    @Column(length = 2000)
    private String descripcion;

    @NotBlank
    private String categoria;

    @NotBlank
    private String ubicacion;

    private String estado;
    private String prioridad;

    @NotBlank
    private String solicitante;

    private String responsable;

    @Column(length = 2000)
    private String comentarios;

    private Long fechaCreacion;

    @Column(columnDefinition = "LONGTEXT")
    private String fotoProblema;
}