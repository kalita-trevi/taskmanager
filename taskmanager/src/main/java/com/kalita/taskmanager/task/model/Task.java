package com.kalita.taskmanager.task.model;

import com.kalita.taskmanager.usuario.model.Usuario;
import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Boolean completed;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public Task() {}

    public Task(Long id, String title, String description, Boolean completed, Usuario usuario) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.usuario = usuario;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
