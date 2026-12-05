package com.example.taskmanager.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanager.R
import com.example.taskmanager.model.Task

class CompletedTaskAdapter(
    private var tasks: List<Task>,
    private val onRestore: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<CompletedTaskViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CompletedTaskViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)

        return CompletedTaskViewHolder(
            layoutInflater.inflate(
                R.layout.item_completed_task, parent, false
            )
        )
    }

    override fun onBindViewHolder(
        holder: CompletedTaskViewHolder,
        position: Int
    ) {
        val item = tasks[position]
        holder.render(item, onRestore, onDelete)
    }

    override fun getItemCount(): Int = tasks.size

    fun updateTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}