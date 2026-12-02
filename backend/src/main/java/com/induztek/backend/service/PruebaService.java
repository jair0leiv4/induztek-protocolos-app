package com.induztek.backend.service;

import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Prueba;
import com.induztek.backend.repository.EquipoRepository;
import com.induztek.backend.repository.PruebaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PruebaService {

    private final PruebaRepository repository;
    private final EquipoRepository equipoRepository;

    public PruebaService(PruebaRepository repository, EquipoRepository equipoRepository) {
        this.repository = repository;
        this.equipoRepository = equipoRepository;
    }

    @Transactional(readOnly = true)
    public List<Prueba> findAll() { return repository.findAllByOrderByFechaMillisDesc(); }

    @Transactional(readOnly = true)
    public List<Prueba> findByEquipo(String codigo) {
        return repository.findByCodigoEquipoOrderByFechaMillisDesc(codigo);
    }

    @Transactional(readOnly = true)
    public Prueba findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prueba no encontrada: " + id));
    }

    @Transactional
    public Prueba create(Prueba p) {
        validarEquipo(p.getCodigoEquipo());
        p.setId(null);
        return repository.save(p);
    }

    @Transactional
    public Prueba update(Long id, Prueba data) {
        Prueba p = findById(id);
        validarEquipo(data.getCodigoEquipo());
        p.setCodigoEquipo(data.getCodigoEquipo());
        p.setTension(data.getTension());
        p.setAislacion(data.getAislacion());
        p.setFechaMillis(data.getFechaMillis());
        p.setFotoPath(data.getFotoPath());
        p.setLatitud(data.getLatitud());
        p.setLongitud(data.getLongitud());
        p.setRegistradaPor(data.getRegistradaPor());
        return repository.save(p);
    }

    @Transactional
    public void delete(Long id) { repository.delete(findById(id)); }

    private void validarEquipo(String codigo) {
        if (!equipoRepository.existsById(codigo)) {
            throw new ResourceNotFoundException("Equipo no encontrado: " + codigo);
        }
    }
}
