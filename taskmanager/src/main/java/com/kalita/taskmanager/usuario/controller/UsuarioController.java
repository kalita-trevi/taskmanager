package com.kalita.taskmanager.usuario.controller;

import com.kalita.taskmanager.usuario.dto.RequestDto;
import com.kalita.taskmanager.usuario.dto.ResponseDto;
import com.kalita.taskmanager.usuario.model.Usuario;
import com.kalita.taskmanager.usuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> getUsuarios() {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    public ResponseEntity<ResponseDto> criarUsuario(@RequestBody RequestDto requestDto) {
        ResponseDto response = usuarioService.criarUsuario(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        usuarioService.excluirUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDto> atualizarUsuario(
            @RequestBody RequestDto requestDto,
            @PathVariable Long id) {
        ResponseDto response = usuarioService.atualizarUsuario(requestDto, id);
        return ResponseEntity.ok(response);
    }
}

