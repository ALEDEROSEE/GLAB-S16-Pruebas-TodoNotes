package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import org.hamcrest.Matchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Test

/**
 * Pruebas locales (JVM) de [getActiveAndCompletedStats].
 */
class StatisticsUtilsTest {

    @Test
    fun getActiveAndCompletedStats_noCompleted_returnsHundredZero() {
        // Given: una sola tarea y esta activa
        val tasks = listOf<Task>(
            Task("title", "desc", isCompleted = false)
        )

        // When: se calculan las estadisticas
        val result = getActiveAndCompletedStats(tasks)

        // Then: 0 % completadas y 100 % activas
        assertThat(result.activeTasksPercent, `is`(100f))
        assertThat(result.completedTasksPercent, `is`(0f))
    }

    @Test
    fun getActiveAndCompletedStats_noActive_returnsZeroHundred() {
        // Given: una sola tarea y ya esta completada
        val tasks = listOf(
            Task("title", "desc", isCompleted = true)
        )

        // When
        val result = getActiveAndCompletedStats(tasks)

        // Then: 0 % activas y 100 % completadas
        assertThat(result.activeTasksPercent, `is`(0f))
        assertThat(result.completedTasksPercent, `is`(100f))
    }

    @Test
    fun getActiveAndCompletedStats_both_returnsFortySixty() {
        // Given: 2 completadas y 3 activas (5 en total)
        val tasks = listOf(
            Task("title", "desc", isCompleted = true),
            Task("title", "desc", isCompleted = true),
            Task("title", "desc", isCompleted = false),
            Task("title", "desc", isCompleted = false),
            Task("title", "desc", isCompleted = false)
        )

        // When
        val result = getActiveAndCompletedStats(tasks)

        // Then: 2/5 = 40 % completadas y 3/5 = 60 % activas
        assertThat(result.completedTasksPercent, `is`(40f))
        assertThat(result.activeTasksPercent, `is`(60f))
    }

    // --- TDD: primero las pruebas del bug, despues el arreglo ---

    @Test
    fun getActiveAndCompletedStats_empty_returnsZeros() {
        // When: no hay ninguna tarea
        val result = getActiveAndCompletedStats(emptyList())

        // Then: los dos porcentajes deben ser 0
        assertThat(result.activeTasksPercent, `is`(0f))
        assertThat(result.completedTasksPercent, `is`(0f))
    }

    @Test
    fun getActiveAndCompletedStats_error_returnsZeros() {
        // When: hubo un error al cargar las tareas y la lista llega como null
        val result = getActiveAndCompletedStats(null)

        // Then: los dos porcentajes deben ser 0
        assertThat(result.activeTasksPercent, `is`(0f))
        assertThat(result.completedTasksPercent, `is`(0f))
    }
}
