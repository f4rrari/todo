package com.f4rrari.todobackend.service

import com.f4rrari.todobackend.model.Task
import com.f4rrari.todobackend.repository.TaskRepository
import org.springframework.stereotype.Service

@Service
class TaskService(
    private val taskRepository: TaskRepository
) {

    fun getAll(): List<Task> {
        return taskRepository.findAll()
    }

    fun create(title: String): Task {
        val task = Task(
            title = title,
            done = false
        )
        return taskRepository.save(task)
    }

    fun update(id: Long, title: String?, done: Boolean?): Task? {
        val oldTask = taskRepository.findById(id).orElse(null) ?: return null

        val updatedTask = oldTask.copy(
            title = title ?: oldTask.title,
            done = done ?: oldTask.done,
            updatedAt = java.time.LocalDateTime.now()
        )

        return taskRepository.save(updatedTask)
    }

    fun delete(id: Long): Boolean {
        if (!taskRepository.existsById(id)) {
            return false
        }

        taskRepository.deleteById(id)
        return true
    }
}