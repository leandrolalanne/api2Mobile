package com.example.recordatorios.domain

/* Funciones sobre colecciones. Ninguna modifica la lista original. */

/** Set: las categorías usadas, sin repetir. */
fun categoriasSinRepetir(recordatorios: List<Recordatorio>): Set<Categoria> =
    recordatorios.map { it.categoria }.toSet()

fun filtrarPorEstado(recordatorios: List<Recordatorio>, estado: EstadoRecordatorio): List<Recordatorio> =
    recordatorios.filter { it.estado == estado }

fun filtrarPorPrioridad(recordatorios: List<Recordatorio>, prioridad: Prioridad): List<Recordatorio> =
    recordatorios.filter { it.prioridad == prioridad }

fun pendientes(recordatorios: List<Recordatorio>): List<Recordatorio> =
    recordatorios.filter { it.estaPendiente() }

/** De mayor a menor prioridad. */
fun ordenarPorPrioridad(recordatorios: List<Recordatorio>): List<Recordatorio> =
    recordatorios.sortedByDescending { it.prioridad.nivel }
