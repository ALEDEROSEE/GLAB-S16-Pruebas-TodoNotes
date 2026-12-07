package com.example.android.architecture.blueprints.todoapp.statistics

import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertRangeInfoEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Pruebas de UI de [StatisticsScreen] con Compose: se dibuja solo el composable (sin Activity,
 * ViewModel ni base de datos) y se revisa el arbol de semantica.
 * Los textos esperados asumen el emulador en ingles (String.format con punto decimal).
 */
@RunWith(AndroidJUnit4::class)
class StatisticsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun statisticsScreen_twoOfFiveCompleted_showsFortySixty() {
        // Given: 3 activas y 2 completadas (el mismo caso del paso 7)
        composeTestRule.setContent {
            TodoComposeTheme {
                StatisticsScreen(activePercent = 60f, completedPercent = 40f, empty = false, error = false)
            }
        }

        // Then: los dos porcentajes se ven y la barra marca 0.4 de 1
        composeTestRule.onNodeWithText("Active tasks: 60.0%").assertIsDisplayed()
        composeTestRule.onNodeWithText("Completed tasks: 40.0%").assertIsDisplayed()
        composeTestRule.onNodeWithTag(StatisticsTags.PROGRESS)
            .assertRangeInfoEquals(ProgressBarRangeInfo(0.4f, 0f..1f))
    }

    @Test
    fun statisticsScreen_empty_showsNoTasksAndHidesPercentages() {
        // Given: no hay tareas (el caso que antes daba NaN)
        composeTestRule.setContent {
            TodoComposeTheme {
                StatisticsScreen(activePercent = 0f, completedPercent = 0f, empty = true, error = false)
            }
        }

        // Then: mensaje de lista vacia y nada de porcentajes ni barra
        composeTestRule.onNodeWithText("You have no tasks.").assertIsDisplayed()
        composeTestRule.onNodeWithTag(StatisticsTags.ACTIVE).assertDoesNotExist()
        composeTestRule.onNodeWithTag(StatisticsTags.PROGRESS).assertDoesNotExist()
    }

    @Test
    fun statisticsScreen_error_showsErrorMessage() {
        // Given: hubo un error al cargar (statistics_frag.xml nunca mostraba este texto)
        composeTestRule.setContent {
            TodoComposeTheme {
                StatisticsScreen(activePercent = 0f, completedPercent = 0f, empty = false, error = true)
            }
        }

        // Then
        composeTestRule.onNodeWithText("Error loading statistics.").assertIsDisplayed()
        composeTestRule.onNodeWithTag(StatisticsTags.COMPLETED).assertDoesNotExist()
    }
}
