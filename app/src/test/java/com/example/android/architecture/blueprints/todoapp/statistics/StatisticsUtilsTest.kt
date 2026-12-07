package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Pruebas locales (JVM) de [getActiveAndCompletedStats].
 */
class StatisticsUtilsTest {

    @Test
    fun getActiveAndCompletedStats_noCompleted_returnsHundredZero() {
        // Una sola tarea y esta activa
        val tasks = listOf<Task>(
            Task("title", "desc", isCompleted = false)
        )

        // Se llama a la funcion con esa lista
        val result = getActiveAndCompletedStats(tasks)

        // 0 % completadas y 100 % activas
        assertEquals(result.completedTasksPercent, 0f)
        assertEquals(result.activeTasksPercent, 100f)
    }
}
