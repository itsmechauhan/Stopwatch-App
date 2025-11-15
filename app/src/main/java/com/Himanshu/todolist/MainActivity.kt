package com.Himanshu.todolist

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.Himanshu.todolist.adapter.TaskAdapter
import com.Himanshu.todolist.databinding.ActivityMainBinding
import com.Himanshu.todolist.model.Task
import com.Himanshu.todolist.viewmodel.TaskViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TaskAdapter(
            tasks = mutableListOf(),                // REQUIRED
            onDelete = { taskViewModel.deleteTask(it) },
            onChecked = { taskViewModel.updateTask(it) }
        )


        binding.recyclerViewTasks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewTasks.adapter = adapter

        taskViewModel.allTasks.observe(this) { tasks ->
            adapter.setTasks(tasks)
        }

        // Add Task Button
        binding.fabAddTask.setOnClickListener { showAddTaskDialog() }

        // Stopwatch Button
        binding.stopwatch.setOnClickListener {
            val intent = Intent(this, StopwatchActivity::class.java)
            startActivity(intent)
        }
    }

    private fun showAddTaskDialog() {
        val input = EditText(this)
        input.hint = "Enter task name"

        MaterialAlertDialogBuilder(this)
            .setTitle("Add New Task")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val taskName = input.text.toString()
                if (taskName.isNotEmpty()) {
                    taskViewModel.addTask(Task(title = taskName))
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
