package com.example.jwtdem.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
public class TokenService {

    private final JwtEncoder jwtEncoder;

    public TokenService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();
        String authrorities=authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(" "));
        JwtClaimsSet set= JwtClaimsSet.builder()
                .expiresAt(now.plus(5, ChronoUnit.MINUTES))
                .issuedAt(now)
                .issuer("self")
                .subject(authentication.getName())
                .claim("scp", authrorities)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(set)).getTokenValue();
    }


}
