package pe.edu.galaxy.training.java.ms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.edu.galaxy.training.java.ms.dto.UsuarioRequest;
import pe.edu.galaxy.training.java.ms.dto.UsuarioResponse;
import pe.edu.galaxy.training.java.ms.entity.UsuarioEntity;
import pe.edu.galaxy.training.java.ms.exception.ResourceNotFoundException;
import pe.edu.galaxy.training.java.ms.mapper.UsuarioMapper;
import pe.edu.galaxy.training.java.ms.repository.UsuarioRepository;
import pe.edu.galaxy.training.java.ms.service.UsuarioService;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Page<UsuarioResponse> findAll(Pageable pageable) {
        return usuarioRepository.findAllByState("1", pageable)
                .map(usuarioMapper::toResponse);
    }

    @Override
    public UsuarioResponse findById(Long id) {
        UsuarioEntity usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> handlerNotFoundException(id));

        return usuarioMapper.toResponse(usuario);
    }

    @Override
    public Long create(UsuarioRequest request) {
        UsuarioEntity usuario = usuarioMapper.toEntity(request);
        UsuarioEntity resUsuarioEntity = usuarioRepository.save(usuario);
        return resUsuarioEntity.getId();
    }

    @Override
    public void update(Long id, UsuarioRequest request) {
        UsuarioEntity usuario = usuarioRepository.findById(id)
                .filter(u -> u.getState().equals("1"))
                .orElseThrow(() -> handlerNotFoundException(id));

        usuario.setNombres(request.nombres());
        usuario.setApellidos(request.apellidos());
        usuario.setCorreo(request.correo());
        usuario.setPassword(request.password());
        usuario.setRol(request.rol());

        usuarioRepository.save(usuario);
    }

    @Override
    public void delete(Long id) {
        UsuarioEntity usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> handlerNotFoundException(id));

        usuario.setState("0");
        usuarioRepository.save(usuario);
    }

    private RuntimeException handlerNotFoundException(Long id) {
        return new ResourceNotFoundException(
                "Usuario no encontrado con id: " + id
        );
    }
}