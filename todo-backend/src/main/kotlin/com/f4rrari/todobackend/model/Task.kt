package com.f4rrari.todobackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
data class Task(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,

    val title: String = "",

    val done: Boolean = false,

    val createdAt: LocalDateTime = LocalDateTime.now(),

    val updatedAt: LocalDateTime = LocalDateTime.now()
)

data class CreateTaskRequest(
    val title: String
)

data class UpdateTaskRequest(
    val title: String? = null,
    val done: Boolean? = null
)