package com.example.recordatorios.domain

import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy")

fun Recordatorio.estaPendiente(): Boolean = estado == EstadoRecordatorio.Pendiente

/** Vencido: tiene fecha límite pasada y todavía no se completó. */
fun Recordatorio.estaVencido(hoy: LocalDate = LocalDate.now()): Boolean =
    estado != EstadoRecordatorio.Completado && fechaLimite?.isBefore(hoy) == true

fun Recordatorio.fechaTexto(): String? = fechaLimite?.format(formatoFecha)

fun Prioridad.texto(): String = when (this) {
    Prioridad.Alta -> "Alta"
    Prioridad.Media -> "Media"
    Prioridad.Baja -> "Baja"
}

fun EstadoRecordatorio.texto(): String = when (this) {
    EstadoRecordatorio.Pendiente -> "Pendiente"
    EstadoRecordatorio.EnCurso -> "En curso"
    EstadoRecordatorio.Completado -> "Completado"
}
