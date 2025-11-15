package com.Himanshu.todolist.viewmodel


import android.app.Application
import androidx.lifecycle.*
import com.Himanshu.todolist.database.TaskDatabase
import com.Himanshu.todolist.model.Task
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = TaskDatabase.getDatabase(application).taskDao()
    val allTasks = dao.getAllTasks()

    fun addTask(task: Task) = viewModelScope.launch {
        dao.insertTask(task)
    }

    fun deleteTask(task: Task) = viewModelScope.launch {
        dao.deleteTask(task)
    }

    fun updateTask(task: Task) = viewModelScope.launch {
        dao.updateTask(task)
    }
}
