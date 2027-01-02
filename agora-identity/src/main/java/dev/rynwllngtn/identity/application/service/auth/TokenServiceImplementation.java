package dev.rynwllngtn.identity.application.service.auth;

import dev.rynwllngtn.identity.application.dto.auth.LoginRequestDto;
import dev.rynwllngtn.identity.application.dto.auth.LoginResponseDto;
import dev.rynwllngtn.identity.application.exception.WrongPasswordException;
import dev.rynwllngtn.identity.application.service.IdentityService;
import dev.rynwllngtn.identity.domain.Identity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenServiceImplementation implements TokenService {

    private final IdentityService identityService;

    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    @Value("${jwt.issuer}")
    private String iss;

    private String generateToken(UUID identityId, int expireIn) {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(iss)
                .issuedAt(now)
                .expiresAt(now.plus(expireIn, ChronoUnit.MINUTES))
                .subject(identityId.toString())
                .build();
        return this.jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    @Override
    public LoginResponseDto login(LoginRequestDto requestDto) {
        Identity identity = identityService.findByCpf(requestDto.cpf());
        if (!passwordEncoder.matches(requestDto.password(), identity.getPassword())) {
            throw new WrongPasswordException("A senha não confere com a atual!");
        }
        String token = generateToken(identity.getId(), 15);
        return new LoginResponseDto(token);
    }

}