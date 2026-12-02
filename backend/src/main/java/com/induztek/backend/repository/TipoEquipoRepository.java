package com.induztek.backend.repository;

import com.induztek.backend.model.TipoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TipoEquipoRepository extends JpaRepository<TipoEquipo, Long> {
    List<TipoEquipo> findAllByOrderByNombreAsc();
    boolean existsByNombreIgnoreCase(String nombre);
}
