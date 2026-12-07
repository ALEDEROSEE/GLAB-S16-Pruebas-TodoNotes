package com.example.android.architecture.blueprints.todoapp.tasks

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.hamcrest.CoreMatchers.nullValue
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Prueba local del [TasksViewModel]. El ViewModel pide un Application en su constructor,
 * por eso se usa AndroidX Test (ApplicationProvider) con el runner AndroidJUnit4 + Robolectric.
 */
@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    // Sujeto bajo prueba
    private lateinit var tasksViewModel: TasksViewModel

    // Ejecuta cada tarea de Architecture Components de forma sincrona
    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Before
    fun setupViewModel() {
        tasksViewModel = TasksViewModel(ApplicationProvider.getApplicationContext())
    }

    @Test
    fun addNewTask_setsNewTaskEvent() {
        // When: se agrega una tarea nueva
        tasksViewModel.addNewTask()

        // Then: se dispara el evento para abrir la pantalla de nueva tarea
        val value = tasksViewModel.newTaskEvent.getOrAwaitValue()
        assertThat(value.getContentIfNotHandled(), not(nullValue()))
    }

    @Test
    fun setFilterAllTasks_tasksAddViewVisible() {
        // When: el filtro es "todas las tareas"
        tasksViewModel.setFiltering(TasksFilterType.ALL_TASKS)

        // Then: el boton de agregar tarea debe estar visible
        assertThat(tasksViewModel.tasksAddViewVisible.getOrAwaitValue(), `is`(true))
    }
}
