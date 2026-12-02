package com.induztek.protocolos.network

import com.induztek.protocolos.model.Equipo
import com.induztek.protocolos.model.Prueba
import com.induztek.protocolos.model.TipoEquipo
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

// Paso 3 de la guía: cada función es un endpoint del backend Spring Boot
interface ApiService {

    // ---------- Usuarios ----------
    @POST("api/usuarios/login")
    suspend fun login(@Body request: LoginRequest): Response<UsuarioResponse>

    @GET("api/usuarios")
    suspend fun listarUsuarios(): Response<List<UsuarioResponse>>

    @POST("api/usuarios")
    suspend fun crearUsuario(@Body usuario: UsuarioRequest): Response<UsuarioResponse>

    @PUT("api/usuarios/{id}")
    suspend fun actualizarUsuario(@Path("id") id: Long, @Body usuario: UsuarioRequest): Response<UsuarioResponse>

    @DELETE("api/usuarios/{id}")
    suspend fun eliminarUsuario(@Path("id") id: Long): Response<Unit>

    // ---------- Tipos de equipo ----------
    @GET("api/tipos-equipo")
    suspend fun listarTipos(): Response<List<TipoEquipo>>

    @POST("api/tipos-equipo")
    suspend fun crearTipo(@Body tipo: TipoEquipo): Response<TipoEquipo>

    @PUT("api/tipos-equipo/{id}")
    suspend fun actualizarTipo(@Path("id") id: Long, @Body tipo: TipoEquipo): Response<TipoEquipo>

    @DELETE("api/tipos-equipo/{id}")
    suspend fun eliminarTipo(@Path("id") id: Long): Response<Unit>

    // ---------- Equipos ----------
    @GET("api/equipos")
    suspend fun listarEquipos(): Response<List<Equipo>>

    @POST("api/equipos")
    suspend fun crearEquipo(@Body equipo: Equipo): Response<Equipo>

    @PUT("api/equipos/{codigo}")
    suspend fun actualizarEquipo(@Path("codigo") codigo: String, @Body equipo: Equipo): Response<Equipo>

    @DELETE("api/equipos/{codigo}")
    suspend fun eliminarEquipo(@Path("codigo") codigo: String): Response<Unit>

    @GET("api/equipos/{codigo}/pruebas")
    suspend fun pruebasDeEquipo(@Path("codigo") codigo: String): Response<List<Prueba>>

    // ---------- Pruebas ----------
    @GET("api/pruebas")
    suspend fun listarPruebas(): Response<List<Prueba>>

    @POST("api/pruebas")
    suspend fun crearPrueba(@Body prueba: Prueba): Response<Prueba>

    @PUT("api/pruebas/{id}")
    suspend fun actualizarPrueba(@Path("id") id: Long, @Body prueba: Prueba): Response<Prueba>

    @DELETE("api/pruebas/{id}")
    suspend fun eliminarPrueba(@Path("id") id: Long): Response<Unit>
}
