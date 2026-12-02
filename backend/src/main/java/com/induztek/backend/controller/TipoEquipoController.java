package com.induztek.backend.controller;

import com.induztek.backend.model.TipoEquipo;
import com.induztek.backend.service.TipoEquipoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-equipo")
public class TipoEquipoController {

    private final TipoEquipoService service;

    public TipoEquipoController(TipoEquipoService service) { this.service = service; }

    @GetMapping
    public List<TipoEquipo> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public TipoEquipo getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TipoEquipo create(@Valid @RequestBody TipoEquipo t) { return service.create(t); }

    @PutMapping("/{id}")
    public TipoEquipo update(@PathVariable Long id, @Valid @RequestBody TipoEquipo t) {
        return service.update(id, t);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
