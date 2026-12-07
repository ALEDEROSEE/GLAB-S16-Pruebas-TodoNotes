package com.example.android.architecture.blueprints.todoapp.tasks

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Prueba local del [TasksViewModel]. El ViewModel pide un Application en su constructor,
 * por eso se usa AndroidX Test (ApplicationProvider) con el runner AndroidJUnit4.
 */
@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    @Test
    fun addNewTask_setsNewTaskEvent() {
        // Given: un TasksViewModel nuevo
        val tasksViewModel = TasksViewModel(ApplicationProvider.getApplicationContext())

        // When: se agrega una tarea nueva
        tasksViewModel.addNewTask()

        // Then: se dispara el evento para abrir la pantalla de nueva tarea
        // TODO comprobar el LiveData (paso 9)
    }
}
