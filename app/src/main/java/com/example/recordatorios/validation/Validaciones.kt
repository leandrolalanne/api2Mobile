package com.example.recordatorios.validation

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.EstadoRecordatorio
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.domain.Recordatorio
import java.time.LocalDate

/*
 * Reglas de validación. Cada función devuelve null si el dato es válido
 * o el mensaje de error si no lo es. Un dato inválido no es una excepción.
 */

const val MIN_CARACTERES_TITULO = 4
const val MAX_CARACTERES_TITULO = 60
const val MAX_CARACTERES_DESCRIPCION = 200

fun validarId(id: Int): String? =
    if (id > 0) null else "El id tiene que ser mayor a 0"

fun validarTitulo(titulo: String): String? {
    val limpio = titulo.trim()
    return when {
        limpio.isEmpty() -> "El título es obligatorio"
        limpio.length < MIN_CARACTERES_TITULO -> "El título necesita al menos $MIN_CARACTERES_TITULO caracteres"
        limpio.length > MAX_CARACTERES_TITULO -> "El título no puede superar los $MAX_CARACTERES_TITULO caracteres"
        else -> null
    }
}

fun validarDescripcion(descripcion: String?): String? =
    if ((descripcion?.length ?: 0) > MAX_CARACTERES_DESCRIPCION) {
        "La descripción no puede superar los $MAX_CARACTERES_DESCRIPCION caracteres"
    } else {
        null
    }

fun validarCategoria(categoria: Categoria?, opciones: List<Categoria>): String? = when {
    categoria == null -> "Seleccioná una categoría"
    categoria !in opciones -> "La categoría no es válida"
    else -> null
}

fun validarPrioridad(prioridad: Prioridad?): String? =
    if (prioridad == null) "Seleccioná una prioridad" else null

/** Un recordatorio pendiente no puede tener la fecha límite en el pasado. */
fun validarFechaLimite(
    fechaLimite: LocalDate?,
    estado: EstadoRecordatorio,
    hoy: LocalDate = LocalDate.now()
): String? =
    if (estado == EstadoRecordatorio.Pendiente && fechaLimite != null && fechaLimite.isBefore(hoy)) {
        "Un recordatorio pendiente no puede tener la fecha límite vencida"
    } else {
        null
    }

/** Todos los errores del recordatorio. Si la lista está vacía, es válido. */
fun validarRecordatorio(recordatorio: Recordatorio, hoy: LocalDate = LocalDate.now()): List<String> =
    listOfNotNull(
        validarId(recordatorio.id),
        validarTitulo(recordatorio.titulo),
        validarDescripcion(recordatorio.descripcion),
        validarFechaLimite(recordatorio.fechaLimite, recordatorio.estado, hoy)
    )
