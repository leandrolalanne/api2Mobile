package com.example.recordatorios.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recordatorios.R
import com.example.recordatorios.data.DatosSimulados
import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.domain.prioridades
import com.example.recordatorios.domain.texto
import com.example.recordatorios.ui.theme.RecordatoriosTheme

/*
 * Campos controlados: no guardan el dato, lo reciben por parámetro y avisan
 * cada cambio con una lambda. El valor pertenece al formulario.
 * El error se muestra con isError, un texto y semantics (no solo con el color).
 */

@Composable
fun CampoTexto(
    valor: String,
    onValorChange: (String) -> Unit,
    etiqueta: String,
    mensajeError: String?,
    modifier: Modifier = Modifier,
    ayuda: String? = null,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorChange,
        label = { Text(etiqueta) },
        isError = mensajeError != null,
        supportingText = {
            when {
                mensajeError != null -> Text(mensajeError)
                ayuda != null -> Text(ayuda)
            }
        },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3,
        modifier = modifier
            .fillMaxWidth()
            .semantics { if (mensajeError != null) error(mensajeError) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorCategoria(
    seleccionada: Categoria?,
    opciones: List<Categoria>,
    onCategoriaChange: (Categoria) -> Unit,
    mensajeError: String?,
    modifier: Modifier = Modifier
) {
    // Solo el menú abierto o cerrado es estado del componente
    var expandido by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expandido,
        onExpandedChange = { expandido = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = seleccionada?.nombre ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.campo_categoria)) },
            placeholder = { Text(stringResource(R.string.seleccionar_categoria)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
            isError = mensajeError != null,
            supportingText = { mensajeError?.let { Text(it) } },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
                .semantics { if (mensajeError != null) error(mensajeError) }
        )
        ExposedDropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
            opciones.forEach { categoria ->
                DropdownMenuItem(
                    text = { Text(categoria.nombre) },
                    onClick = {
                        onCategoriaChange(categoria)
                        expandido = false
                    }
                )
            }
        }
    }
}

@Composable
fun SelectorPrioridad(
    seleccionada: Prioridad?,
    onPrioridadChange: (Prioridad) -> Unit,
    mensajeError: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .selectableGroup()
            .semantics { if (mensajeError != null) error(mensajeError) }
    ) {
        Text(stringResource(R.string.campo_prioridad), style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            prioridades.forEach { prioridad ->
                // Toda la fila responde al toque, no solo el círculo
                Row(
                    modifier = Modifier
                        .selectable(
                            selected = prioridad == seleccionada,
                            onClick = { onPrioridadChange(prioridad) },
                            role = Role.RadioButton
                        )
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = prioridad == seleccionada, onClick = null)
                    Text(prioridad.texto(), Modifier.padding(start = 4.dp))
                }
            }
        }
        if (mensajeError != null) {
            Text(
                mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CamposFormularioPreview() {
    RecordatoriosTheme {
        Column(Modifier.padding(16.dp)) {
            CampoTexto(
                valor = "Ir",
                onValorChange = {},
                etiqueta = "Título",
                mensajeError = "El título necesita al menos 4 caracteres"
            )
            SelectorCategoria(
                seleccionada = DatosSimulados.salud,
                opciones = DatosSimulados.categorias,
                onCategoriaChange = {},
                mensajeError = null
            )
            SelectorPrioridad(
                seleccionada = null,
                onPrioridadChange = {},
                mensajeError = "Seleccioná una prioridad"
            )
        }
    }
}
