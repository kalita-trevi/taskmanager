package com.kalita.taskmanager.task.service;

import com.kalita.taskmanager.task.dto.TaskRequest;
import com.kalita.taskmanager.task.dto.TaskResponse;
import com.kalita.taskmanager.task.model.Task;
import com.kalita.taskmanager.task.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public TaskResponse criarTask(TaskRequest taskRequest) {
        Task task = new Task();

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setCompleted(taskRequest.getCompleted());

        Task savedTask = taskRepository.save(task);

        return  new TaskResponse(savedTask);


    }
}
