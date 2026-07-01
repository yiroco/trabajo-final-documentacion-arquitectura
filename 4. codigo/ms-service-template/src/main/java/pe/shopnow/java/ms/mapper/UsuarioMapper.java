package pe.edu.galaxy.training.java.ms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.galaxy.training.java.ms.dto.UsuarioRequest;
import pe.edu.galaxy.training.java.ms.dto.UsuarioResponse;
import pe.edu.galaxy.training.java.ms.entity.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    UsuarioEntity toEntity(UsuarioRequest request);

    UsuarioResponse toResponse(UsuarioEntity entity);

}