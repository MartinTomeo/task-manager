package com.example.taskmanager.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmanager.adapter.CompletedTaskAdapter
import com.example.taskmanager.databinding.ActivityCompletedBinding
import com.example.taskmanager.model.Task
import com.example.taskmanager.viewmodel.TaskViewModel

class CompletedActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCompletedBinding
    private lateinit var completedTaskAdapter: CompletedTaskAdapter

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCompletedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initObservers()
        initListeners()
    }

    private fun initRecyclerView() {
        completedTaskAdapter = CompletedTaskAdapter(
            tasks = emptyList(),
            onRestore = { task ->
                taskViewModel.toggleTask(task.id)
            },
            onDelete = { task ->
                showDeleteDialog(task)
            }
        )

        binding.rvCompletedTasks.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.rvCompletedTasks.adapter = completedTaskAdapter
    }

    private fun initObservers() {
        taskViewModel.completedTasks.observe(this) { tasks ->
            completedTaskAdapter.updateTasks(tasks)
            binding.tvCompletedCount.text =
                "${tasks.size} tareas completadas"
        }
    }

    private fun initListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun showDeleteDialog(task: Task) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar tarea")
            .setMessage("¿Deseás eliminar ${task.title}?")
            .setPositiveButton("Eliminar") { _, _ ->
                taskViewModel.deleteTask(task.id)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}