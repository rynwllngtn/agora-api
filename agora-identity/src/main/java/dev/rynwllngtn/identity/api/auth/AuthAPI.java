package dev.rynwllngtn.identity.api.auth;

import dev.rynwllngtn.identity.application.dto.auth.LoginRequestDto;
import dev.rynwllngtn.identity.application.dto.auth.LoginResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(
        name = "Endpoints para Auth"
)
public interface AuthAPI {

    @Operation(
            summary = "Rota para login de Identity",
            operationId = "login"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Login realizado com sucesso",
            content = @Content(
                    schema = @Schema(
                            implementation = LoginResponseDto.class
                    )
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Erro de validação",
            content = @Content
    )
    @ApiResponse(
            responseCode = "401",
            description = "Credenciais inválidas",
            content = @Content
    )
    @PostMapping(value = "/login", produces = "application/json")
    default ResponseEntity<LoginResponseDto> login(
            @Parameter(
                    description = "RequestBody para login de Identity",
                    required = true
            )
            @RequestBody @Valid LoginRequestDto requestDto) {
        throw new UnsupportedOperationException();
    }

}