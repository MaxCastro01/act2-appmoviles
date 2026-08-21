package com.example.actividad_2_desarrollo_de_aplicaciones_moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.actividad_2_desarrollo_de_aplicaciones_moviles.ui.theme.Actividad_2_desarrollo_de_aplicaciones_movilesTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            Actividad_2_desarrollo_de_aplicaciones_movilesTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    AppTareas(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AppTareas(
    modifier: Modifier = Modifier
) {
    val tareas = remember {

        mutableStateListOf<Tarea>().apply {

            addAll(Datos.tareas)
        }
    }

    val gestor = remember {

        Gestor(tareas)
    }

    var mostrarNuevaTarea by remember {
        mutableStateOf(false)
    }

    if (mostrarNuevaTarea) {

        NuevaTareaScreen(
            onVolver = {
                mostrarNuevaTarea = false
            },
            onAgregarTarea = { titulo, descripcion, prioridad ->

                val agregada = gestor.agregarTarea(
                    titulo = titulo,
                    descripcion = descripcion,
                    prioridad = prioridad
                )

                if (agregada) {
                    mostrarNuevaTarea = false
                }
            },
            modifier = modifier
        )

    } else {

        ListaTareas(
            tareas = tareas,
            onCambiarEstado = { indice, completada ->

                gestor.cambiarEstado(
                    indice = indice,
                    completada = completada
                )
            },
            onNuevaTarea = {

                mostrarNuevaTarea = true
            },
            modifier = modifier
        )
    }
}
@Composable
fun NuevaTareaScreen(
    onVolver: () -> Unit,
    onAgregarTarea: (
        String,
        String?,
        String
    ) -> Unit,
    modifier: Modifier = Modifier
) {

    var titulo by remember {
        mutableStateOf("")
    }

    var descripcion by remember {
        mutableStateOf("")
    }

    var prioridad by remember {
        mutableStateOf("Media")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = onVolver
        ) {

            Text(
                text = "← Atrás"
            )
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Nueva Tarea",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "TÍTULO"
        )

        OutlinedTextField(
            value = titulo,
            onValueChange = {
                titulo = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Escribe el título de la tarea...")
            },
            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "DESCRIPCIÓN"
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                descripcion = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp),
            placeholder = {
                Text(
                    "Añade detalles adicionales..."
                )
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "PRIORIDAD"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            OpcionPrioridad(
                texto = "Baja",
                seleccionada = prioridad == "Baja",
                onClick = {
                    prioridad = "Baja"
                }
            )

            OpcionPrioridad(
                texto = "Media",
                seleccionada = prioridad == "Media",
                onClick = {
                    prioridad = "Media"
                }
            )

            OpcionPrioridad(
                texto = "Alta",
                seleccionada = prioridad == "Alta",
                onClick = {
                    prioridad = "Alta"
                }
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Button(
            onClick = {

                onAgregarTarea(
                    titulo,
                    descripcion.ifBlank { null },
                    prioridad
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Añadir Tarea"
            )
        }
    }
}
@Composable
fun ListaTareas(
    tareas: List<Tarea>,
    onCambiarEstado: (Int, Boolean) -> Unit,
    onNuevaTarea: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Mis Tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Hoy, 24 de Octubre",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "${tareas.count { it.completada }} / ${tareas.size}"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            itemsIndexed(tareas) { indice, tarea ->

                FilaTarea(
                    tarea = tarea,
                    onCambiarEstado = { nuevoEstado ->

                        onCambiarEstado(
                            indice,
                            nuevoEstado
                        )
                    }
                )
            }
        }

        Button(
            onClick = onNuevaTarea,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "+ Añadir tarea"
            )
        }
    }
}

@Composable
fun FilaTarea(
    tarea: Tarea,
    onCambiarEstado: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Checkbox(
            checked = tarea.completada,
            onCheckedChange = onCambiarEstado
        )

        Text(
            text = tarea.titulo,
            modifier = Modifier
                .padding(
                    start = 8.dp,
                    top = 12.dp
                ),
            textDecoration =
                if (tarea.completada) {
                    TextDecoration.LineThrough
                } else {
                    TextDecoration.None
                }
        )
    }
}
@Composable
fun OpcionPrioridad(
    texto: String,
    seleccionada: Boolean,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier.padding(4.dp)
    ) {

        RadioButton(
            selected = seleccionada,
            onClick = onClick
        )

        Text(
            text = texto,
            modifier = Modifier.padding(
                top = 12.dp
            )
        )
    }
}