package com.example.taskmanager.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanager.databinding.ItemCompletedTaskBinding
import com.example.taskmanager.model.Task

class CompletedTaskViewHolder(view: View) :
    RecyclerView.ViewHolder(view) {

    private val binding = ItemCompletedTaskBinding.bind(view)

    fun render(
        task: Task,
        onRestore: (Task) -> Unit,
        onDelete: (Task) -> Unit
    ) {
        binding.tvTaskTitle.text = task.title
        binding.tvTaskDescription.text = task.description

        binding.btnRestore.setOnClickListener {
            onRestore(task)
        }

        binding.btnDelete.setOnClickListener {
            onDelete(task)
        }
    }
}