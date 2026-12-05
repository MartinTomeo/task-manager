package com.example.taskmanager.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmanager.databinding.ActivityTaskBinding
import com.example.taskmanager.model.Task
import com.example.taskmanager.viewmodel.TaskViewModel

class TaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskBinding

    private val taskViewModel: TaskViewModel by viewModels()

    private var selectedTask: Task? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initTask()
        initListeners()
    }

    private fun initTask() {
        val taskId = intent.getIntExtra("task_id", -1)

        if (taskId == -1) return

        val task = taskViewModel.getTaskById(taskId)

        if (task == null) {
            Toast.makeText(
                this,
                "Tarea no encontrada",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        selectedTask = task

        binding.tvTitle.text = "Editar tarea"
        binding.etTaskTitle.setText(task.title)
        binding.etTaskDescription.setText(task.description)
        binding.btnSave.text = "Guardar cambios"
    }

    private fun initListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSave.setOnClickListener {
            saveTask()
        }
    }

    private fun saveTask() {
        val title = binding.etTaskTitle.text.toString().trim()
        val description = binding.etTaskDescription.text.toString().trim()

        if (title.isBlank()) {
            binding.tilTaskTitle.error = "Ingresá un título"
            return
        }

        binding.tilTaskTitle.error = null

        val task = selectedTask

        if (task == null) {
            taskViewModel.addTask(title, description)
        } else {
            taskViewModel.updateTask(
                task.copy(
                    title = title,
                    description = description
                )
            )
        }

        finish()
    }
}