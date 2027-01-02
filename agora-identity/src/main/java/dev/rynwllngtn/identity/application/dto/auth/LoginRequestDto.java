package dev.rynwllngtn.identity.application.dto.auth;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record LoginRequestDto(
        @NotBlank(message = "O cpf não pode ser vazio")
        @CPF(message = "O cpf deve ser válido")
        String cpf,
        @NotBlank(message = "A senha não pode ser vazia")
        String password
) {}