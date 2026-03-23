package com.springback.backend.security;

import javax.crypto.SecretKey;

import io.jsonwebtoken.security.Keys;

public class TokenJWTConfig {
   //LA LLAVE
// public static final SecretKey SECRET_KEY= Jwts.SIG.HS256.key().build();

private static final String SECRET_STRING =
        "clave-dev-super-secreta-1234567890";

public static final SecretKey SECRET_KEY =
        Keys.hmacShaKeyFor(SECRET_STRING.getBytes());
public static final String PREFIX_TOKEN="Bearer ";

public static final String HEADER_AUTHORIZATION="Authorization";
public static final String CONTENT_TYPE="application/json";
}
