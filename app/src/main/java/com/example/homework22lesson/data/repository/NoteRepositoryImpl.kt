package com.example.homework22lesson.data.repository

import com.example.homework22lesson.domain.entity.Note
import com.example.homework22lesson.domain.repository.NoteRepository
import java.util.Date

class NoteRepositoryImpl : NoteRepository {
    private val notes = mutableListOf<Note>()
    private var nextId = 0L

    override suspend fun getNotes(): List<Note> {
        return notes.sortedByDescending { it.createdAt }
    }

    override suspend fun addNote(text: String) {
        notes.add(Note(nextId++, text, Date()))
    }

    override suspend fun deleteNote(id: Long) {
        notes.removeAll { it.id == id }
    }

    override suspend fun updateNote(note: Note) {
        val index = notes.indexOfFirst { it.id == note.id }
        if (index != -1) {
            notes[index] = note
        }
    }
}