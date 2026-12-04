package com.example.recordatorios

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.EstadoRecordatorio
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.domain.Recordatorio
import com.example.recordatorios.validation.validarCategoria
import com.example.recordatorios.validation.validarDescripcion
import com.example.recordatorios.validation.validarFechaLimite
import com.example.recordatorios.validation.validarPrioridad
import com.example.recordatorios.validation.validarRecordatorio
import com.example.recordatorios.validation.validarTitulo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ValidacionesTest {

    private val hoy = LocalDate.of(2026, 12, 1)
    private val salud = Categoria(3, "Salud")

    @Test
    fun `titulo vacio o con espacios es invalido`() {
        assertEquals("El título es obligatorio", validarTitulo(""))
        assertEquals("El título es obligatorio", validarTitulo("   "))
    }

    @Test
    fun `titulo respeta los limites de caracteres`() {
        assertNotNull(validarTitulo("Ir"))
        assertNotNull(validarTitulo(" Gym "))
        assertNull(validarTitulo("Ir al médico"))
        assertNotNull(validarTitulo("a".repeat(61)))
    }

    @Test
    fun `descripcion es opcional`() {
        assertNull(validarDescripcion(null))
        assertNotNull(validarDescripcion("a".repeat(201)))
    }

    @Test
    fun `categoria tiene que estar entre las opciones`() {
        val opciones = listOf(salud)
        assertNotNull(validarCategoria(null, opciones))
        assertNotNull(validarCategoria(Categoria(9, "Otra"), opciones))
        assertNull(validarCategoria(salud, opciones))
    }

    @Test
    fun `prioridad es obligatoria`() {
        assertNotNull(validarPrioridad(null))
        assertNull(validarPrioridad(Prioridad.Media))
    }

    @Test
    fun `pendiente con fecha pasada es invalido pero completado no`() {
        val ayer = hoy.minusDays(1)
        assertNotNull(validarFechaLimite(ayer, EstadoRecordatorio.Pendiente, hoy))
        assertNull(validarFechaLimite(ayer, EstadoRecordatorio.Completado, hoy))
        assertNull(validarFechaLimite(null, EstadoRecordatorio.Pendiente, hoy))
    }

    @Test
    fun `validarRecordatorio junta todos los errores`() {
        val invalido = Recordatorio(0, "", salud, Prioridad.Alta, EstadoRecordatorio.Pendiente)
        assertEquals(2, validarRecordatorio(invalido, hoy).size)

        val valido = Recordatorio(1, "Turno médico", salud, Prioridad.Alta, EstadoRecordatorio.Pendiente)
        assertTrue(validarRecordatorio(valido, hoy).isEmpty())
    }
}
