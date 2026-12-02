package com.induztek.protocolos.network

// Paso 2 de la guía: data classes con los mismos nombres que el JSON del backend.
// Equipo, TipoEquipo y Prueba ya existen en model/ y coinciden con el JSON, así que se reutilizan.

data class LoginRequest(
    val email: String,
    val password: String
)

data class UsuarioRequest(
    val nombre: String,
    val email: String,
    val password: String,
    val rol: String
)

// El backend nunca devuelve la contraseña
data class UsuarioResponse(
    val id: Long,
    val nombre: String,
    val email: String,
    val rol: String
)
