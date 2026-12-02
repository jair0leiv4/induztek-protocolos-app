package com.induztek.backend.dto;

import com.induztek.backend.model.Usuario;

/** Nunca devuelve la clave. */
public record UsuarioResponse(Long id, String nombre, String email, String rol) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getEmail(), u.getRol());
    }
}
