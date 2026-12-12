package com.mpaztickets.mpaz.service;

import com.mpaztickets.mpaz.model.Usuario;
import com.mpaztickets.mpaz.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repo;

    public Usuario registrar(Usuario u) {
        if (repo.findByCorreo(u.getCorreo()).isPresent())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Correo ya registrado");
        u.setId(null);
        return repo.save(u);
    }

    public Usuario login(String correo, String contrasena) {
        return repo.findByCorreo(correo)
            .filter(u -> u.getContrasena().equals(contrasena))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public List<Usuario> listarPorRol(String rol) {
        return repo.findByRolIgnoreCase(rol);
    }

    public Usuario obtener(Integer id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public Usuario actualizar(Integer id, Usuario datos) {
        Usuario u = obtener(id);
        u.setNombre(datos.getNombre());
        u.setCorreo(datos.getCorreo());
        u.setRol(datos.getRol());
        if (datos.getContrasena() != null && !datos.getContrasena().isBlank())
            u.setContrasena(datos.getContrasena());
        return repo.save(u);
    }

    public void eliminar(Integer id) {
        repo.delete(obtener(id));
    }

    public Usuario buscarPorCorreo(String correo) {
        return repo.findByCorreo(correo)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public Usuario recuperarContrasena(String correo, String nuevaContrasena) {
        if (nuevaContrasena == null || nuevaContrasena.length() < 6)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña debe tener al menos 6 caracteres");
        Usuario u = buscarPorCorreo(correo);
        u.setContrasena(nuevaContrasena);
        return repo.save(u);
    }
}