package com.kalita.taskmanager.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 3, message = "Título deve ter no mínimo 3 caracteres")
    private String title;

    private String description;

    private Boolean completed;

    @NotNull(message = "usuarioId é obrigatório")
    private Long usuarioId;
}
