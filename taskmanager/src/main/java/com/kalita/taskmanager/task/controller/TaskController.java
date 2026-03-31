package com.kalita.taskmanager.task.controller;

import com.kalita.taskmanager.task.dto.TaskRequest;
import com.kalita.taskmanager.task.dto.TaskResponse;
import com.kalita.taskmanager.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> listarTodas() {
        List<TaskResponse> tasks = taskService.listarTodasAsTasks();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TaskResponse>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<TaskResponse> tasks = taskService.listarTasksPorUsuario(usuarioId);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> criarTask(@RequestBody @Valid TaskRequest taskRequest) {
        TaskResponse response = taskService.criarTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> editarTask(@PathVariable Long id, @RequestBody @Valid TaskRequest taskRequest) {
        TaskResponse response = taskService.editarTask(id, taskRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTask(@PathVariable Long id) {
        taskService.deletarTask(id);
        return ResponseEntity.noContent().build();
    }
}
