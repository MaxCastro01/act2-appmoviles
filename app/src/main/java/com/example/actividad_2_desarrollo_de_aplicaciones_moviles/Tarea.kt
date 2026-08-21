package com.example.actividad_2_desarrollo_de_aplicaciones_moviles

data class Tarea(
    val titulo: String,
    val descripcion: String?,
    val prioridad: String,
    var completada: Boolean = false
)