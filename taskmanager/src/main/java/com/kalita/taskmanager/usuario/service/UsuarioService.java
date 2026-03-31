package com.kalita.taskmanager.usuario.service;

import com.kalita.taskmanager.usuario.dto.RequestDto;
import com.kalita.taskmanager.usuario.dto.ResponseDto;
import com.kalita.taskmanager.usuario.model.Usuario;
import com.kalita.taskmanager.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ResponseDto criarUsuario(RequestDto requestDto) {
        Usuario usuario = new Usuario();
        usuario.setNome(requestDto.getNome());
        usuario.setEmail(requestDto.getEmail());
        usuario.setSenha(requestDto.getSenha());

        Usuario salvo = usuarioRepository.save(usuario);
        return new ResponseDto(salvo);
    }

    @Transactional
    public ResponseDto atualizarUsuario(RequestDto requestDto, Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNome(requestDto.getNome());
        usuario.setEmail(requestDto.getEmail());
        usuario.setSenha(requestDto.getSenha());

        Usuario atualizado = usuarioRepository.save(usuario);
        return new ResponseDto(atualizado);
    }

    @Transactional
    public void excluirUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}

