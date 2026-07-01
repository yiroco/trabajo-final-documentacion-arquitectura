package pe.edu.galaxy.training.java.ms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "User creation or update request")
public record UsuarioRequest(

        @Schema(description = "User first names", example = "Juan Carlos")
        @NotBlank(message = "Nombres son obligatorios")
        String nombres,

        @Schema(description = "User last names", example = "Perez Gomez")
        @NotBlank(message = "Apellidos son obligatorios")
        String apellidos,

        @Schema(description = "User email", example = "juan.perez@shopnow.com")
        @NotBlank(message = "Correo es obligatorio")
        @Email(message = "Correo no válido")
        String correo,

        @Schema(description = "User password", example = "Password123")
        @NotBlank(message = "Password es obligatorio")
        @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
        String password,

        @Schema(description = "User role", example = "CLIENTE")
        @NotBlank(message = "Rol es obligatorio")
        String rol

) {
}