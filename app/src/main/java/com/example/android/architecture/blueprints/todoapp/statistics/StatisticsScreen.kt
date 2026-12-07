package com.example.android.architecture.blueprints.todoapp.statistics

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.android.architecture.blueprints.todoapp.R

/** Tags para encontrar los nodos desde las pruebas de Compose. */
object StatisticsTags {
    const val ACTIVE = "stats_active_text"
    const val COMPLETED = "stats_completed_text"
    const val PROGRESS = "stats_progress"
    const val EMPTY = "stats_empty_text"
    const val ERROR = "stats_error_text"
}

/**
 * Pantalla de estadisticas en Jetpack Compose (reemplaza a statistics_frag.xml).
 * No tiene estado propio: recibe los valores ya calculados, por eso se puede probar sola
 * con createComposeRule() sin ViewModel ni base de datos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    activePercent: Float,
    completedPercent: Float,
    empty: Boolean,
    error: Boolean,
    modifier: Modifier = Modifier,
    loading: Boolean = false,
    onRefresh: () -> Unit = {}
) {
    PullToRefreshBox(isRefreshing = loading, onRefresh = onRefresh, modifier = modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            val estilo = MaterialTheme.typography.titleMedium
            when {
                error -> Text(
                    stringResource(R.string.statistics_error), style = estilo,
                    modifier = Modifier.testTag(StatisticsTags.ERROR)
                )
                empty -> Text(
                    stringResource(R.string.statistics_no_tasks), style = estilo,
                    modifier = Modifier.testTag(StatisticsTags.EMPTY)
                )
                else -> {
                    Text(
                        stringResource(R.string.statistics_active_tasks, activePercent), style = estilo,
                        modifier = Modifier.testTag(StatisticsTags.ACTIVE)
                    )
                    Text(
                        stringResource(R.string.statistics_completed_tasks, completedPercent), style = estilo,
                        modifier = Modifier.testTag(StatisticsTags.COMPLETED)
                    )
                    Spacer(Modifier.height(16.dp))
                    // Barra con el avance (porcentaje de tareas completadas)
                    LinearProgressIndicator(
                        progress = { completedPercent / 100f },
                        trackColor = Color(0xFFC8E6C9),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .testTag(StatisticsTags.PROGRESS)
                    )
                }
            }
        }
    }
}

/** Version con estado: lee los LiveData del ViewModel. */
@Composable
fun StatisticsRoute(viewModel: StatisticsViewModel) {
    val active by viewModel.activeTasksPercent.observeAsState(0f)
    val completed by viewModel.completedTasksPercent.observeAsState(0f)
    val empty by viewModel.empty.observeAsState(false)
    val error by viewModel.error.observeAsState(false)
    val loading by viewModel.dataLoading.observeAsState(false)
    StatisticsScreen(
        activePercent = active,
        completedPercent = completed,
        empty = empty,
        error = error,
        loading = loading,
        onRefresh = viewModel::refresh
    )
}

/** Colores de la app (colorAccent #2E7D32) para que la parte en Compose no desentone. */
@Composable
fun TodoComposeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF2E7D32),
            surface = Color(0xFFFAFAFA),
            background = Color(0xFFFAFAFA)
        ),
        content = content
    )
}

@Preview(showBackground = true)
@Composable
private fun StatisticsScreenPreview() {
    TodoComposeTheme { StatisticsScreen(activePercent = 60f, completedPercent = 40f, empty = false, error = false) }
}
