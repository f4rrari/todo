package com.f4rrari.todobackend.controller

import com.f4rrari.todobackend.model.CreateTaskRequest
import com.f4rrari.todobackend.model.Task
import com.f4rrari.todobackend.model.UpdateTaskRequest
import com.f4rrari.todobackend.service.TaskService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = ["http://localhost:5173"])
class TaskController(
    private val taskService: TaskService
) {

    @GetMapping
    fun getTasks(): List<Task> {
        return taskService.getAll()
    }

    @PostMapping
    fun createTask(@RequestBody request: CreateTaskRequest): Task {
        return taskService.create(request.title)
    }

    @PutMapping("/{id}")
    fun updateTask(
        @PathVariable id: Long,
        @RequestBody request: UpdateTaskRequest
    ): ResponseEntity<Task> {
        val updatedTask = taskService.update(id, request.title, request.done)
        return if (updatedTask != null) {
            ResponseEntity.ok(updatedTask)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deleteTask(@PathVariable id: Long): ResponseEntity<Void> {
        return if (taskService.delete(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}