package com.induztek.protocolos.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Paso 4 de la guía: instancia única de Retrofit
object RetrofitClient {

    // ---------- Elige a dónde se conecta la app (cambia solo la línea de BASE_URL) ----------

    // Backend en tu PC (Laragon + Spring Boot) visto desde el EMULADOR de Android Studio
    private const val URL_EMULADOR = "http://10.0.2.2:8080/"

    // Backend en tu PC visto desde un CELULAR REAL en la misma WiFi (pon la IP de tu PC: ipconfig)
    private const val URL_CELULAR_WIFI = "http://192.168.1.50:8080/"

    // Backend publicado en Railway o Render (HTTPS)
    private const val URL_NUBE = "https://TU-APP.up.railway.app/"

    private const val BASE_URL = URL_EMULADOR   // <-- cambia aquí: URL_EMULADOR, URL_CELULAR_WIFI o URL_NUBE

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
