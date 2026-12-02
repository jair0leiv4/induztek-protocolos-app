package com.induztek.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "pruebas")
public class Prueba {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código del equipo es obligatorio")
    @Column(nullable = false)
    private String codigoEquipo;

    @NotNull(message = "La tensión es obligatoria")
    private Double tension;

    @NotNull(message = "La aislación es obligatoria")
    private Double aislacion;

    @NotNull(message = "La fecha es obligatoria")
    private Long fechaMillis;

    private String fotoPath;
    private Double latitud;
    private Double longitud;
    private String registradaPor = "";

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoEquipo() { return codigoEquipo; }
    public void setCodigoEquipo(String codigoEquipo) { this.codigoEquipo = codigoEquipo; }
    public Double getTension() { return tension; }
    public void setTension(Double tension) { this.tension = tension; }
    public Double getAislacion() { return aislacion; }
    public void setAislacion(Double aislacion) { this.aislacion = aislacion; }
    public Long getFechaMillis() { return fechaMillis; }
    public void setFechaMillis(Long fechaMillis) { this.fechaMillis = fechaMillis; }
    public String getFotoPath() { return fotoPath; }
    public void setFotoPath(String fotoPath) { this.fotoPath = fotoPath; }
    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }
    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }
    public String getRegistradaPor() { return registradaPor; }
    public void setRegistradaPor(String registradaPor) { this.registradaPor = registradaPor; }
}
