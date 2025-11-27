package com.example.homework22lesson.presentation.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework22lesson.data.repository.NoteRepositoryImpl
import com.example.homework22lesson.databinding.ActivityMainBinding
import com.example.homework22lesson.presentation.di.NotesViewModelFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: NotesViewModel by viewModels {
        NotesViewModelFactory(NoteRepositoryImpl())
    }

    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        adapter = NotesAdapter(
            onNoteClick = { note ->
                viewModel.setEditNote(note)
                binding.editText.setText(note.text)
            },
            onDeleteClick = { note ->
                viewModel.deleteNote(note.id)
            }
        )
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun setupObservers() {
        viewModel.notes.observe(this) { notes ->
            adapter.submitList(notes)
        }

        viewModel.editNote.observe(this) { note ->
            binding.button.text = if (note != null) "Обновить" else "Создать"
        }
    }

    private fun setupClickListeners() {
        binding.button.setOnClickListener {
            val text = binding.editText.text.toString()
            if (viewModel.editNote.value != null) {
                viewModel.updateNote(text)
            } else {
                viewModel.addNote(text)
            }
            binding.editText.text.clear()
        }
    }
}