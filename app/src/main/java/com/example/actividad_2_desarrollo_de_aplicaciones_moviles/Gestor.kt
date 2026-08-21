package com.example.actividad_2_desarrollo_de_aplicaciones_moviles

class Gestor(
    private val tareas: MutableList<Tarea>
) : OperacionesTareas {
    override fun agregarTarea(
        titulo: String,
        descripcion: String?,
        prioridad: String
    ): Boolean {
        return try {
            if (titulo.isBlank()) {
                throw IllegalArgumentException("El título no puede estar vacío")
            }
            val nuevaTarea = Tarea(
                titulo = titulo,
                descripcion = descripcion,
                prioridad = prioridad,
                completada = false
            )
            tareas.add(nuevaTarea)
            true
        } catch (e: IllegalArgumentException) {
            false
        }
    }

    override fun obtenerPendientes(): List<Tarea> {
        return tareas.filter { !it.completada }
    }

    fun filtrarPorPrioridad(prioridad: String): List<Tarea> {
        return tareas.filter {
            it.prioridad == prioridad
        }
    }

    fun cambiarEstado(
        indice: Int,
        completada: Boolean
    ): Boolean {

        return try {

            if (indice !in tareas.indices) {
                throw IndexOutOfBoundsException("La tarea no existe")
            }

            tareas[indice] = tareas[indice].copy(
                completada = completada
            )

            true

        } catch (e: IndexOutOfBoundsException) {

            false
        }
    }
}