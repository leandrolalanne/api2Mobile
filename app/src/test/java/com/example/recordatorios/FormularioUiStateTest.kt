package com.example.recordatorios

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.ui.state.FormularioUiState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FormularioUiStateTest {

    private val trabajo = Categoria(1, "Trabajo")
    private val completo = FormularioUiState(
        titulo = "Reunión de equipo",
        categoria = trabajo,
        prioridad = Prioridad.Media,
        categorias = listOf(trabajo)
    )

    @Test
    fun `formulario completo es valido`() {
        assertTrue(completo.esValido)
    }

    @Test
    fun `sin prioridad o con titulo corto no es valido`() {
        assertFalse(completo.copy(prioridad = null).esValido)
        assertFalse(completo.copy(titulo = "  Ir  ").esValido)
    }

    @Test
    fun `categoria que no esta en las opciones no es valida`() {
        assertFalse(completo.copy(categoria = Categoria(5, "Otra")).esValido)
    }
}
