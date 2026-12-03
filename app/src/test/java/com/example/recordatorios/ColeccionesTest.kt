package com.example.recordatorios

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.EstadoRecordatorio
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.domain.Recordatorio
import com.example.recordatorios.domain.categoriasSinRepetir
import com.example.recordatorios.domain.estaVencido
import com.example.recordatorios.domain.filtrarPorEstado
import com.example.recordatorios.domain.filtrarPorPrioridad
import com.example.recordatorios.domain.ordenarPorPrioridad
import com.example.recordatorios.domain.pendientes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ColeccionesTest {

    private val trabajo = Categoria(1, "Trabajo")
    private val salud = Categoria(3, "Salud")

    private val lista = listOf(
        Recordatorio(1, "Informe", trabajo, Prioridad.Baja, EstadoRecordatorio.Pendiente),
        Recordatorio(2, "Dentista", salud, Prioridad.Alta, EstadoRecordatorio.Completado),
        Recordatorio(3, "Reunión", trabajo, Prioridad.Media, EstadoRecordatorio.EnCurso),
        Recordatorio(4, "Correr", salud, Prioridad.Alta, EstadoRecordatorio.Pendiente)
    )

    @Test
    fun `el Set no repite categorias`() {
        assertEquals(setOf(trabajo, salud), categoriasSinRepetir(lista))
    }

    @Test
    fun `filtra por estado y por prioridad`() {
        assertEquals(listOf(2), filtrarPorEstado(lista, EstadoRecordatorio.Completado).map { it.id })
        assertEquals(listOf(2, 4), filtrarPorPrioridad(lista, Prioridad.Alta).map { it.id })
        assertEquals(listOf(1, 4), pendientes(lista).map { it.id })
    }

    @Test
    fun `ordena de mayor a menor prioridad sin modificar la lista`() {
        assertEquals(listOf(2, 4, 3, 1), ordenarPorPrioridad(lista).map { it.id })
        assertEquals(listOf(1, 2, 3, 4), lista.map { it.id })
    }

    @Test
    fun `copy crea un recordatorio nuevo`() {
        val original = lista[0]
        val completado = original.copy(estado = EstadoRecordatorio.Completado)
        assertEquals(EstadoRecordatorio.Pendiente, original.estado)
        assertEquals(EstadoRecordatorio.Completado, completado.estado)
    }

    @Test
    fun `vencido solo si la fecha paso y no esta completado`() {
        val hoy = LocalDate.of(2026, 12, 1)
        val atrasado = lista[2].copy(fechaLimite = hoy.minusDays(1))
        assertTrue(atrasado.estaVencido(hoy))
        assertFalse(atrasado.copy(estado = EstadoRecordatorio.Completado).estaVencido(hoy))
    }
}
