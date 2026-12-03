package com.example.recordatorios.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
val PrioridadAlta = Color(0xFFD32F2F)
val PrioridadMedia = Color(0xFFF9A825)
val PrioridadBaja = Color(0xFF388E3C)

/** Map: color de cada categoría según su nombre. */
val coloresPorCategoria: Map<String, Color> = mapOf(
    "Trabajo" to Color(0xFF1E88E5),
    "Estudio" to Color(0xFF8E24AA),
    "Salud" to Color(0xFF00897B),
    "Personal" to Color(0xFFFB8C00)
)

val ColorCategoriaPorDefecto = Color(0xFF757575)
