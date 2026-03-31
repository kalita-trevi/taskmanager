package com.kalita.taskmanager.task.controller;

import com.kalita.taskmanager.task.dto.TaskRequest;
import com.kalita.taskmanager.task.dto.TaskResponse;
import com.kalita.taskmanager.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponse criarTask(@RequestBody @Valid TaskRequest taskRequest) {
        return taskService.criarTask(taskRequest);
    }

    @PutMapping("/{id}")
    public TaskResponse editarTask(@PathVariable Long id, @RequestBody @Valid TaskRequest taskRequest) {
        return taskService.editarTask(id, taskRequest);
    }

    @DeleteMapping("/{id}")
    public void deletarTask(@PathVariable Long id) {
        taskService.deletarTask(id);
    }
}
