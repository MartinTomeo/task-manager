package com.example.taskmanager.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmanager.adapter.TaskAdapter
import com.example.taskmanager.databinding.ActivityMainBinding
import com.example.taskmanager.model.Task
import com.example.taskmanager.viewmodel.TaskViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var taskAdapter: TaskAdapter

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initObservers()
        initListeners()
    }

    private fun initRecyclerView() {
        taskAdapter = TaskAdapter(
            tasks = emptyList(),
            onComplete = { task ->
                taskViewModel.toggleTask(task.id)
            },
            onEdit = { task ->
                openTaskActivity(task.id)
            },
            onDelete = { task ->
                showDeleteDialog(task)
            }
        )

        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = taskAdapter
    }

    private fun initObservers() {
        taskViewModel.pendingTasks.observe(this) { tasks ->
            taskAdapter.updateTasks(tasks)
            binding.tvPendingCount.text = tasks.size.toString()
        }

        taskViewModel.completedTasks.observe(this) { tasks ->
            binding.tvCompletedCount.text = tasks.size.toString()
        }
    }

    private fun initListeners() {
        binding.fabAddTask.setOnClickListener {
            openTaskActivity()
        }

        binding.cardCompleted.setOnClickListener {
            val intent = Intent(this, CompletedActivity::class.java)
            startActivity(intent)
        }
    }

    private fun openTaskActivity(taskId: Int? = null) {
        val intent = Intent(this, TaskActivity::class.java)

        taskId?.let {
            intent.putExtra("task_id", it)
        }

        startActivity(intent)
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