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

        usuarioRepository.save(usuario);
        return new ResponseDto(usuario);
    }

    @Transactional
    public ResponseDto atualizarUsuario(RequestDto requestDto, Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNome(requestDto.getNome());
        usuario.setEmail(requestDto.getEmail());
        usuario.setSenha(requestDto.getSenha());

         usuarioRepository.save(usuario);
        return new ResponseDto(usuario);
    }

    @Transactional
    public void excluirUsuario(Long id) {
        usuarioRepository.findById(id).
               orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
            usuarioRepository.deleteById(id);
    }



    public List<ResponseDto> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(ResponseDto::new)
                .toList();
    }

    public ResponseDto buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));


        return new ResponseDto(usuario);
    }
}

