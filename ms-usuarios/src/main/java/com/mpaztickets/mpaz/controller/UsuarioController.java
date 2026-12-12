package com.mpaztickets.mpaz.controller;

import com.mpaztickets.mpaz.model.Usuario;
import com.mpaztickets.mpaz.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService service;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario registro(@Valid @RequestBody Usuario u) {
        return service.registrar(u);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequest r) {
        return service.login(r.correo(), r.contrasena());
    }

    @PutMapping("/recuperar")
    public Usuario recuperar(@RequestBody RecuperarRequest r) {
        return service.recuperarContrasena(r.correo(), r.nuevaContrasena());
    }
    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/rol/{rol}")
    public List<Usuario> listarPorRol(@PathVariable String rol) {
        return service.listarPorRol(rol);
    }

    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id, @RequestBody Usuario u) {
        return service.actualizar(id, u);
    }

    @GetMapping("/buscar")
    public Usuario buscar(@RequestParam String correo) {
        return service.buscarPorCorreo(correo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}