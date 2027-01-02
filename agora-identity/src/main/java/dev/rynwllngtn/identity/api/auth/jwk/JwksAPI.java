package dev.rynwllngtn.identity.api.auth.jwk;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Tag(
        name = "Endpoint para Jwks"
)
public interface JwksAPI {

    @Operation(
            summary = "Rota para leitura de Jwks",
            operationId = "getJwks"
    )
    @ApiResponse(
            responseCode = "200",
            content = @Content
    )
    @GetMapping(value = "/.well-known/jwks.json", produces = "application/json")
    default Map<String, Object> getJwks() {
        throw new UnsupportedOperationException();
    }

}