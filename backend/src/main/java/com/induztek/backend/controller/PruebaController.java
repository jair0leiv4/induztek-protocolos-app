package com.induztek.backend.controller;

import com.induztek.backend.model.Prueba;
import com.induztek.backend.service.PruebaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pruebas")
public class PruebaController {

    private final PruebaService service;

    public PruebaController(PruebaService service) { this.service = service; }

    @GetMapping
    public List<Prueba> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Prueba getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prueba create(@Valid @RequestBody Prueba p) { return service.create(p); }

    @PutMapping("/{id}")
    public Prueba update(@PathVariable Long id, @Valid @RequestBody Prueba p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
