package dev.rynwllngtn.identity.api.auth.jwk;

import com.nimbusds.jose.jwk.JWKSet;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RequiredArgsConstructor
@RestController
public class JwksController implements JwksAPI {

    private final JWKSet jwkSet;

    @Override
    public Map<String, Object> getJwks() {
        return jwkSet.toPublicJWKSet().toJSONObject();
    }

}