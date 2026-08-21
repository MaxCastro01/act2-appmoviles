package com.example.actividad_2_desarrollo_de_aplicaciones_moviles

interface OperacionesTareas {

    fun agregarTarea(
        titulo: String,
        descripcion: String?,
        prioridad: String
    ): Boolean

    fun obtenerPendientes(): List<Tarea>
}