package com.example.meditrackappv100.entity

import java.util.Date

data class medico (
    val id: Long,
    val nombreCompleto: String,
    val edad: Int,
    val pesoKg: Double,
    val alturaM: Double,
    val presionArterial: String,
    val comentario: String,
    val imc: Double,
    val fechaRegistro: Long
)