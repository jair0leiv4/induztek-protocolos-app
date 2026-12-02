package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Equipo;
import com.induztek.backend.repository.EquipoRepository;
import com.induztek.backend.repository.PruebaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipoService {

    private final EquipoRepository repository;
    private final PruebaRepository pruebaRepository;

    public EquipoService(EquipoRepository repository, PruebaRepository pruebaRepository) {
        this.repository = repository;
        this.pruebaRepository = pruebaRepository;
    }

    @Transactional(readOnly = true)
    public List<Equipo> findAll() { return repository.findAllByOrderByCodigoAsc(); }

    @Transactional(readOnly = true)
    public Equipo findByCodigo(String codigo) {
        return repository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado: " + codigo));
    }

    @Transactional
    public Equipo create(Equipo e) {
        if (repository.existsById(e.getCodigo())) {
            throw new ConflictException("Ya existe un equipo con código " + e.getCodigo());
        }
        return repository.save(e);
    }

    @Transactional
    public Equipo update(String codigo, Equipo data) {
        Equipo e = findByCodigo(codigo);
        e.setTipo(data.getTipo());
        e.setInstalacion(data.getInstalacion());
        return repository.save(e);
    }

    /** Igual que ON DELETE CASCADE en la app: borra también sus pruebas. */
    @Transactional
    public void delete(String codigo) {
        Equipo e = findByCodigo(codigo);
        pruebaRepository.deleteByCodigoEquipo(codigo);
        repository.delete(e);
    }
}
