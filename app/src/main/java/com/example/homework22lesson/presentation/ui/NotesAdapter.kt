package com.example.homework22lesson.presentation.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework22lesson.databinding.ItemNoteBinding
import com.example.homework22lesson.domain.entity.Note
import java.text.SimpleDateFormat
import java.util.Locale

class NotesAdapter(
    private val onNoteClick: (Note) -> Unit,
    private val onDeleteClick: (Note) -> Unit
) : ListAdapter<Note, NotesAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemNoteBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(note: Note) {
            binding.textView.text = note.text
            binding.dateView.text = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                .format(note.createdAt)

            binding.root.setOnClickListener { onNoteClick(note) }
            binding.deleteButton.setOnClickListener { onDeleteClick(note) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Note, newItem: Note) =
            oldItem == newItem
    }
}