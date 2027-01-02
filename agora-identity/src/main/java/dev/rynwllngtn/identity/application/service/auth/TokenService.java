package dev.rynwllngtn.identity.application.service.auth;

import dev.rynwllngtn.identity.application.dto.auth.LoginRequestDto;
import dev.rynwllngtn.identity.application.dto.auth.LoginResponseDto;

public interface TokenService {

    LoginResponseDto login(LoginRequestDto requestDto);

}