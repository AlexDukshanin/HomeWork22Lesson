package com.example.homework22lesson.presentation.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework22lesson.data.repository.NoteRepositoryImpl
import com.example.homework22lesson.domain.entity.Note
import kotlinx.coroutines.launch

class NotesViewModel(
    private val noteRepository: NoteRepositoryImpl
) : ViewModel() {
    private val _notes = MutableLiveData<List<Note>>()
    val notes: LiveData<List<Note>> = _notes

    private val _editNote = MutableLiveData<Note?>()
    val editNote: LiveData<Note?> = _editNote

    init {
        viewModelScope.launch {
            loadNotes()
        }
    }

    fun addNote(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            noteRepository.addNote(text)
            loadNotes()
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch {
            noteRepository.deleteNote(id)
            loadNotes()
        }
    }

    fun setEditNote(note: Note?) {
        _editNote.value = note
    }

    fun updateNote(text: String) {
        val note = _editNote.value ?: return
        viewModelScope.launch {
            noteRepository.updateNote(note.copy(text = text))
            setEditNote(null)
            loadNotes()
        }
    }

    private suspend fun loadNotes() {
        _notes.value = noteRepository.getNotes()
    }
}