package com.example.android.architecture.blueprints.todoapp.statistics

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.contrib.DrawerActions
import androidx.test.espresso.contrib.NavigationViewActions
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.android.architecture.blueprints.todoapp.R
import com.example.android.architecture.blueprints.todoapp.data.Task
import com.example.android.architecture.blueprints.todoapp.data.source.DefaultTasksRepository
import com.example.android.architecture.blueprints.todoapp.tasks.TasksActivity
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Prueba de integracion: la app real (TasksActivity + Room + ViewModel) con la pantalla de
 * estadisticas en Compose. Espresso abre el menu lateral (parte en Views) y la regla de Compose
 * revisa los textos que dibuja el ComposeView del fragment.
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class StatisticsIntegrationTest {

    @get:Rule
    val composeTestRule = createEmptyComposeRule()

    private lateinit var repository: DefaultTasksRepository

    @Before
    fun datosConocidos() = runBlocking {
        // Given: exactamente 5 tareas, 2 completadas (se guardan en Room y en el "servidor" falso)
        repository = DefaultTasksRepository.getRepository(ApplicationProvider.getApplicationContext<Application>())
        repository.deleteAllTasks()
        repository.saveTask(Task("Leer el codelab 5.1", "Testing Basics", isCompleted = true))
        repository.saveTask(Task("Migrar a AGP 9.3.1", "Gradle 9.5 y JDK 25", isCompleted = true))
        repository.saveTask(Task("Pruebas de StatisticsUtils", "TDD"))
        repository.saveTask(Task("Pruebas del ViewModel", "Robolectric"))
        repository.saveTask(Task("Pruebas de Compose", "createComposeRule"))
    }

    @Test
    fun statistics_twoOfFiveCompleted_showsFortySixtyInTheRealApp() {
        ActivityScenario.launch(TasksActivity::class.java).use {
            abrirEstadisticas()

            // Room entrega los datos en otro hilo: se espera a que aparezca el texto
            composeTestRule.esperarTexto("Active tasks: 60.0%")
            composeTestRule.onNodeWithText("Active tasks: 60.0%").assertIsDisplayed()
            composeTestRule.onNodeWithText("Completed tasks: 40.0%").assertIsDisplayed()
        }
    }

    @Test
    fun statistics_noTasks_showsEmptyMessageInTheRealApp() {
        runBlocking { repository.deleteAllTasks() }

        ActivityScenario.launch(TasksActivity::class.java).use {
            abrirEstadisticas()

            composeTestRule.esperarTexto("You have no tasks.")
            composeTestRule.onNodeWithText("You have no tasks.").assertIsDisplayed()
        }
    }

    private fun abrirEstadisticas() {
        onView(withId(R.id.drawer_layout)).perform(DrawerActions.open())
        onView(withId(R.id.nav_view)).perform(NavigationViewActions.navigateTo(R.id.statistics_fragment_dest))
    }

    private fun ComposeTestRule.esperarTexto(texto: String) =
        waitUntil(timeoutMillis = 5_000) { onAllNodes(hasText(texto)).fetchSemanticsNodes().isNotEmpty() }
}
