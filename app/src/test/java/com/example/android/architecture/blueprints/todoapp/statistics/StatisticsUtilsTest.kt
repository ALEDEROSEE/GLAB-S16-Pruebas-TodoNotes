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
}
