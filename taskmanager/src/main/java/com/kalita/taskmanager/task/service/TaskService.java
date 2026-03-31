package com.kalita.taskmanager.task.service;

import com.kalita.taskmanager.task.dto.TaskRequest;
import com.kalita.taskmanager.task.dto.TaskResponse;
import com.kalita.taskmanager.task.model.Task;
import com.kalita.taskmanager.task.repository.TaskRepository;
import com.kalita.taskmanager.usuario.model.Usuario;
import com.kalita.taskmanager.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UsuarioRepository usuarioRepository;

    public TaskService(TaskRepository taskRepository, UsuarioRepository usuarioRepository){
        this.taskRepository = taskRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public TaskResponse criarTask(TaskRequest taskRequest) {
        Usuario usuario = usuarioRepository.findById(taskRequest.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setCompleted(taskRequest.getCompleted());
        task.setUsuario(usuario);

        Task savedTask = taskRepository.save(task);
        return new TaskResponse(savedTask);
    }

    @Transactional
    public TaskResponse editarTask(Long id, TaskRequest taskRequest) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task não encontrada"));

        Usuario usuario = usuarioRepository.findById(taskRequest.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setCompleted(taskRequest.getCompleted());
        task.setUsuario(usuario);

        Task updatedTask = taskRepository.save(task);
        return new TaskResponse(updatedTask);
    }

    @Transactional
    public void deletarTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task não encontrada");
        }
        taskRepository.deleteById(id);
    }

    public List<TaskResponse> listarTasksPorUsuario(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return taskRepository.findByUsuarioId(usuarioId).stream()
                .map(TaskResponse::new)
                .collect(Collectors.toList());
    }

    public List<TaskResponse> listarTodasAsTasks() {
        return taskRepository.findAll().stream()
                .map(TaskResponse::new)
                .collect(Collectors.toList());
    }
}
