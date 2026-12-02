package com.induztek.backend.controller;

import com.induztek.backend.dto.LoginRequest;
import com.induztek.backend.dto.UsuarioRequest;
import com.induztek.backend.dto.UsuarioResponse;
import com.induztek.backend.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) { this.service = service; }

    @GetMapping
    public List<UsuarioResponse> getAll() {
        return service.findAll().stream().map(UsuarioResponse::de).toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponse getById(@PathVariable Long id) {
        return UsuarioResponse.de(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse create(@Valid @RequestBody UsuarioRequest r) {
        return UsuarioResponse.de(service.create(r));
    }

    @PutMapping("/{id}")
    public UsuarioResponse update(@PathVariable Long id, @Valid @RequestBody UsuarioRequest r) {
        return UsuarioResponse.de(service.update(id, r));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }

    @PostMapping("/login")
    public UsuarioResponse login(@Valid @RequestBody LoginRequest r) {
        return UsuarioResponse.de(service.login(r.email(), r.password()));
    }
}
