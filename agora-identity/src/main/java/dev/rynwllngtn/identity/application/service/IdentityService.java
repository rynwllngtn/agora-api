package dev.rynwllngtn.identity.application.service;

import dev.rynwllngtn.identity.application.dto.IdentityCreateRequestDto;
import dev.rynwllngtn.identity.application.dto.IdentityResponseDto;
import dev.rynwllngtn.identity.application.dto.IdentityUpdateEmailRequestDto;
import dev.rynwllngtn.identity.application.dto.IdentityUpdatePasswordRequestDto;
import dev.rynwllngtn.identity.domain.Identity;

import java.util.UUID;

public interface IdentityService {

    IdentityResponseDto findById(UUID id);
    Identity findByCpf(String cpf);

    IdentityResponseDto create(IdentityCreateRequestDto createRequestDto);

    IdentityResponseDto changePassword(UUID id, IdentityUpdatePasswordRequestDto updateRequestDto);
    IdentityResponseDto changeEmail(UUID id, IdentityUpdateEmailRequestDto updateRequestDto);

    IdentityResponseDto activate(UUID id);
    IdentityResponseDto deactivate(UUID id);
    IdentityResponseDto suspend(UUID id);

}