package com.kalita.taskmanager.task.controller;

import com.kalita.taskmanager.task.dto.TaskRequest;
import com.kalita.taskmanager.task.dto.TaskResponse;
import com.kalita.taskmanager.task.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tasks", description = "Operações relacionadas a tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(summary = "Listar todas as tasks", description = "Retorna uma lista de todas as tasks do sistema com informações do usuário responsável")
    public ResponseEntity<List<TaskResponse>> listarTodas() {
        List<TaskResponse> tasks = taskService.listarTodasAsTasks();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar tasks de um usuário", description = "Retorna todas as tasks criadas por um usuário específico")
    public ResponseEntity<List<TaskResponse>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<TaskResponse> tasks = taskService.listarTasksPorUsuario(usuarioId);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    @Operation(summary = "Criar nova task", description = "Cria uma nova task associada a um usuário")
    public ResponseEntity<TaskResponse> criarTask(@RequestBody @Valid TaskRequest taskRequest) {
        TaskResponse response = taskService.criarTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar task", description = "Atualiza os dados de uma task existente")
    public ResponseEntity<TaskResponse> editarTask(@PathVariable Long id, @RequestBody @Valid TaskRequest taskRequest) {
        TaskResponse response = taskService.editarTask(id, taskRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar task", description = "Remove uma task do sistema")
    public ResponseEntity<Void> deletarTask(@PathVariable Long id) {
        taskService.deletarTask(id);
        return ResponseEntity.noContent().build();
    }
}
