package pe.edu.galaxy.training.java.ms.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.edu.galaxy.training.java.ms.dto.UsuarioRequest;
import pe.edu.galaxy.training.java.ms.dto.UsuarioResponse;

public interface UsuarioService {

    Page<UsuarioResponse> findAll(Pageable pageable);

    UsuarioResponse findById(Long id);

    Long create(UsuarioRequest request);

    void update(Long id, UsuarioRequest request);

    void delete(Long id);

}