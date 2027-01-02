package dev.rynwllngtn.identity.api.auth;

import dev.rynwllngtn.identity.application.dto.auth.LoginRequestDto;
import dev.rynwllngtn.identity.application.dto.auth.LoginResponseDto;
import dev.rynwllngtn.identity.application.service.auth.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class AuthController implements AuthAPI {

    private final TokenService tokenService;

    @Override
    public ResponseEntity<LoginResponseDto> login(LoginRequestDto requestDto) {
        LoginResponseDto response = tokenService.login(requestDto);
        return ResponseEntity.ok().body(response);
    }

}