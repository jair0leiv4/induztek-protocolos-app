package com.induztek.backend.service;

import com.induztek.backend.dto.UsuarioRequest;
import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.exception.UnauthorizedException;
import com.induztek.backend.model.Usuario;
import com.induztek.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return repository.findAllByOrderByNombreAsc();
    }

    @Transactional(readOnly = true)
    public Usuario findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public Usuario login(String email, String password) {
        Usuario u = repository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new UnauthorizedException("Correo o contraseña incorrectos"));
        if (!u.getPassword().equals(sha256(password))) {
            throw new UnauthorizedException("Correo o contraseña incorrectos");
        }
        return u;
    }

    @Transactional
    public Usuario create(UsuarioRequest r) {
        if (repository.existsByEmailIgnoreCase(r.email())) {
            throw new ConflictException("El correo ya está registrado: " + r.email());
        }
        Usuario u = new Usuario();
        aplicar(u, r);
        return repository.save(u);
    }

    @Transactional
    public Usuario update(Long id, UsuarioRequest r) {
        Usuario u = findById(id);
        if (repository.existsByEmailIgnoreCaseAndIdNot(r.email(), id)) {
            throw new ConflictException("El correo ya está registrado: " + r.email());
        }
        aplicar(u, r);
        return repository.save(u);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    private void aplicar(Usuario u, UsuarioRequest r) {
        u.setNombre(r.nombre().trim());
        u.setEmail(r.email().trim().toLowerCase());
        u.setPassword(sha256(r.password()));
        u.setRol(r.rol().equalsIgnoreCase("ADMIN") ? "ADMIN" : "TECNICO");
    }

    /** Misma "huella" que usa la app Android (Seguridad.sha256). */
    static String sha256(String texto) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
