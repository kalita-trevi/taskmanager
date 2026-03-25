package com.kalita.taskmanager.task.repository;

import com.kalita.taskmanager.task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  TaskRepository extends JpaRepository<Task, Long> {
}
