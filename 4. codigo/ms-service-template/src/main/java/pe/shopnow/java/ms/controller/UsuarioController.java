package pe.edu.galaxy.training.java.ms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.galaxy.training.java.ms.dto.UsuarioRequest;
import pe.edu.galaxy.training.java.ms.dto.UsuarioResponse;
import pe.edu.galaxy.training.java.ms.service.UsuarioService;

@Tag(name = "Usuarios", description = "User management REST APIs")
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(
            summary = "Get paginated users",
            description = "Returns users using pagination and sorting parameters."
    )
    @GetMapping("/paging")
    public Page<UsuarioResponse> findAll(
            @ParameterObject Pageable pageable
    ) {
        return usuarioService.findAll(pageable);
    }

    @Operation(
            summary = "Get user by ID",
            description = "Returns a single user using its unique identifier."
    )
    @GetMapping("/{id}")
    public UsuarioResponse findById(
            @Parameter(
                    description = "User unique identifier",
                    example = "1",
                    required = true
            )
            @Positive(message = "The user id must be greater than zero")
            @PathVariable Long id
    ) {
        return usuarioService.findById(id);
    }

    @Operation(
            summary = "Create user",
            description = "Creates a new user."
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(
            @Parameter(
                    description = "User data required to create a new user",
                    required = true
            )
            @Valid @RequestBody UsuarioRequest request
    ) {
        usuarioService.create(request);
    }

    @Operation(
            summary = "Update user",
            description = "Updates an existing user using its ID."
    )
    @PutMapping("/{id}")
    public void update(
            @Parameter(
                    description = "User unique identifier",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Parameter(
                    description = "User data required to update an existing user",
                    required = true
            )
            @Valid @RequestBody UsuarioRequest request
    ) {
        usuarioService.update(id, request);
    }

    @Operation(
            summary = "Delete user",
            description = "Deletes an existing user using its unique identifier."
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @Parameter(
                    description = "User unique identifier",
                    example = "1",
                    required = true
            )
            @PathVariable Long id
    ) {
        usuarioService.delete(id);
    }
}