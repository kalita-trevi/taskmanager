package com.kalita.taskmanager.usuario.controller;

import com.kalita.taskmanager.usuario.dto.RequestDto;
import com.kalita.taskmanager.usuario.dto.ResponseDto;
import com.kalita.taskmanager.usuario.model.Usuario;
import com.kalita.taskmanager.usuario.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuários", description = "Operações relacionadas a usuários")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Listar todos os usuários", description = "Retorna uma lista de todos os usuários do sistema")
    public ResponseEntity<List<Usuario>> getUsuarios() {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    @Operation(summary = "Criar novo usuário", description = "Cria um novo usuário no sistema")
    public ResponseEntity<ResponseDto> criarUsuario(@RequestBody RequestDto requestDto) {
        ResponseDto response = usuarioService.criarUsuario(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar usuário", description = "Remove um usuário do sistema")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        usuarioService.excluirUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar usuário", description = "Atualiza os dados de um usuário existente")
    public ResponseEntity<ResponseDto> atualizarUsuario(
            @RequestBody RequestDto requestDto,
            @PathVariable Long id) {
        ResponseDto response = usuarioService.atualizarUsuario(requestDto, id);
        return ResponseEntity.ok(response);
    }
}

