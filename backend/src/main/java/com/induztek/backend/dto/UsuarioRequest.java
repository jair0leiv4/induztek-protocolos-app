package com.induztek.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
        @NotBlank String nombre,
        @NotBlank @Email String email,
        @NotBlank String password,   // clave en texto plano; el servidor la guarda como SHA-256
        @NotBlank String rol) {}
