package com.example.homework22lesson.domain.repository

import com.example.homework22lesson.domain.entity.Note

interface NoteRepository {
    suspend fun getNotes(): List<Note>
    suspend fun addNote(text: String)
    suspend fun deleteNote(id: Long)
    suspend fun updateNote(note: Note)
}