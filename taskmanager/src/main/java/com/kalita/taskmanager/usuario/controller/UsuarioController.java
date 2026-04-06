package com.kalita.taskmanager.usuario.controller;

import com.kalita.taskmanager.usuario.dto.RequestDto;
import com.kalita.taskmanager.usuario.dto.ResponseDto;
import com.kalita.taskmanager.usuario.model.Usuario;
import com.kalita.taskmanager.usuario.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController{

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseDto criarUsuario(@RequestBody @Valid RequestDto requestDto){
        return usuarioService.criarUsuario(requestDto);
    }

    @GetMapping
    public List<ResponseDto> listarUsuarios(){
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public ResponseDto buscarUsuario(@PathVariable Long id){
        return usuarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseDto atualizarUsuario(@RequestBody @Valid RequestDto requestDto, @PathVariable Long id) {
        return usuarioService.atualizarUsuario(requestDto, id);
    }

    @DeleteMapping("/{id}")
    public void excluirUsuario(@PathVariable Long id){
        usuarioService.excluirUsuario(id);
    }
}