package com.induztek.backend.repository;

import com.induztek.backend.model.Prueba;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PruebaRepository extends JpaRepository<Prueba, Long> {
    List<Prueba> findAllByOrderByFechaMillisDesc();
    List<Prueba> findByCodigoEquipoOrderByFechaMillisDesc(String codigoEquipo);
    void deleteByCodigoEquipo(String codigoEquipo);
}
