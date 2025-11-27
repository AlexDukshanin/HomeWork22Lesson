package com.example.homework22lesson.domain.entity

import java.util.Date
data class Note(
    val id: Long,
    val text: String,
    val createdAt: Date
)