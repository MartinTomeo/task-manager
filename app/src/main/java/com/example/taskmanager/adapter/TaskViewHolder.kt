package com.example.taskmanager.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanager.databinding.ItemTaskBinding
import com.example.taskmanager.model.Task

class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemTaskBinding.bind(view)

    fun render(
        task: Task,
        onComplete: (Task) -> Unit,
        onEdit: (Task) -> Unit,
        onDelete: (Task) -> Unit
    ) {
        binding.tvTaskTitle.text = task.title
        binding.tvTaskDescription.text = task.description
        binding.cbCompleted.isChecked = task.isCompleted

        binding.cbCompleted.setOnClickListener {
            onComplete(task)
        }

        binding.btnEdit.setOnClickListener {
            onEdit(task)
        }

        binding.btnDelete.setOnClickListener {
            onDelete(task)
        }
    }
}