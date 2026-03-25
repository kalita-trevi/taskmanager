package com.kalita.taskmanager.task.dto;

import com.kalita.taskmanager.task.model.Task;
import lombok.Getter;


@Getter
public class TaskResponse {
    private Long id;

    private String title;

    private String description;

    private Boolean completed;


    public TaskResponse(Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.completed = task.getCompleted();
    }

}
