package com.example.actividad_2_desarrollo_de_aplicaciones_moviles
object Datos {
    val tareas = listOf(

        Tarea(
            titulo = "Enviar informe mensual",
            descripcion = "Enviar el informe de diseño.",
            prioridad = "Alta",
            completada = true
        ),
        Tarea(
            titulo = "Llamar al médico",
            descripcion = null,
            prioridad = "Media",
            completada = true
        ),
        Tarea(
            titulo = "Responder correos urgentes",
            descripcion = "Revisar correos pendientes.",
            prioridad = "Alta",
            completada = true
        ),
        Tarea(
            titulo = "Comprar ingredientes",
            descripcion = "Comprar ingredientes para la cena.",
            prioridad = "Baja",
            completada = false
        ),
        Tarea(
            titulo = "Preparar presentación del sprint",
            descripcion = "Preparar las diapositivas.",
            prioridad = "Alta",
            completada = false
        ),
        Tarea(
            titulo = "Regar las plantas",
            descripcion = null,
            prioridad = "Baja",
            completada = false
        )
    )
}