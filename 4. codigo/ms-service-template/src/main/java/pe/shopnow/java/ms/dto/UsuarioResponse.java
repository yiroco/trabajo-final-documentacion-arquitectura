package pe.edu.galaxy.training.java.ms.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "User response data")
public record UsuarioResponse(

        @Schema(description = "User unique identifier", example = "1")
        Long id,

        @Schema(description = "User first names", example = "Juan Carlos")
        String nombres,

        @Schema(description = "User last names", example = "Perez Gomez")
        String apellidos,

        @Schema(description = "User email", example = "juan.perez@shopnow.com")
        String correo,

        @Schema(description = "User role", example = "CLIENTE")
        String rol

) {
}