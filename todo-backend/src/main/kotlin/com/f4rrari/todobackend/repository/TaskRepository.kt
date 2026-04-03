package com.f4rrari.todobackend.repository

import com.f4rrari.todobackend.model.Task
import org.springframework.data.jpa.repository.JpaRepository

interface TaskRepository : JpaRepository<Task, Long>