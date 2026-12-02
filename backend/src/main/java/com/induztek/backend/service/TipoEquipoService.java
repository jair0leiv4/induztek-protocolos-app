package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.TipoEquipo;
import com.induztek.backend.repository.TipoEquipoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TipoEquipoService {

    private final TipoEquipoRepository repository;

    public TipoEquipoService(TipoEquipoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<TipoEquipo> findAll() { return repository.findAllByOrderByNombreAsc(); }

    @Transactional(readOnly = true)
    public TipoEquipo findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tipo no encontrado: " + id));
    }

    @Transactional
    public TipoEquipo create(TipoEquipo t) {
        if (repository.existsByNombreIgnoreCase(t.getNombre())) {
            throw new ConflictException("El tipo ya existe: " + t.getNombre());
        }
        t.setId(null);
        return repository.save(t);
    }

    @Transactional
    public TipoEquipo update(Long id, TipoEquipo data) {
        TipoEquipo t = findById(id);
        t.setNombre(data.getNombre());
        return repository.save(t);
    }

    @Transactional
    public void delete(Long id) { repository.delete(findById(id)); }
}
