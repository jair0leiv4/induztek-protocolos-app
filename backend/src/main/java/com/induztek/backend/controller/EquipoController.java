package com.induztek.backend.controller;

import com.induztek.backend.model.Equipo;
import com.induztek.backend.model.Prueba;
import com.induztek.backend.service.EquipoService;
import com.induztek.backend.service.PruebaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService service;
    private final PruebaService pruebaService;

    public EquipoController(EquipoService service, PruebaService pruebaService) {
        this.service = service;
        this.pruebaService = pruebaService;
    }

    @GetMapping
    public List<Equipo> getAll() { return service.findAll(); }

    @GetMapping("/{codigo}")
    public Equipo getByCodigo(@PathVariable String codigo) { return service.findByCodigo(codigo); }

    @GetMapping("/{codigo}/pruebas")
    public List<Prueba> pruebasDe(@PathVariable String codigo) {
        service.findByCodigo(codigo); // 404 si el equipo no existe
        return pruebaService.findByEquipo(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipo create(@Valid @RequestBody Equipo e) { return service.create(e); }

    @PutMapping("/{codigo}")
    public Equipo update(@PathVariable String codigo, @Valid @RequestBody Equipo e) {
        return service.update(codigo, e);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String codigo) { service.delete(codigo); }
}
