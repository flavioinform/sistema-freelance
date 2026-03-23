package com.springback.backend.security.filter;

import static com.springback.backend.security.TokenJWTConfig.CONTENT_TYPE;
import static com.springback.backend.security.TokenJWTConfig.HEADER_AUTHORIZATION;
import static com.springback.backend.security.TokenJWTConfig.PREFIX_TOKEN;
import static com.springback.backend.security.TokenJWTConfig.SECRET_KEY;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.springback.backend.entitties.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

public class JWTAuthtenticationFIlter extends UsernamePasswordAuthenticationFilter{

     private AuthenticationManager authenticationManager;

    public JWTAuthtenticationFIlter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {

        User user = null;
        String username = null;
        String password = null;

        try {
            user = new ObjectMapper().readValue(request.getInputStream(), User.class);
            username = user.getUsername();
            password = user.getPassword();
        } catch (Exception e) {
            e.printStackTrace();
        }

        UsernamePasswordAuthenticationToken authTOken =
                new UsernamePasswordAuthenticationToken(username, password);

        return authenticationManager.authenticate(authTOken);
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
                                            FilterChain chain, Authentication authResult)
            throws IOException, ServletException {

        //clase de spring security , sirve para la implementacion, y autenticacion ,capa de seguridad
        UserDetails user = (UserDetails) authResult.getPrincipal();

        String username = user.getUsername();

        // toma nuestro roles de apartir del JPAuserservice
        Collection<? extends GrantedAuthority> roles = authResult.getAuthorities();

        List<String> authorities = roles.stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        // ✅ authorities como ARRAY real
        Claims claims = Jwts.claims()
                .add("authorities", authorities)
                .build();

        String token = Jwts.builder()
                .subject(username)
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 3600000))
                .issuedAt(new Date())
                .signWith(SECRET_KEY)
                .compact();

        response.addHeader(HEADER_AUTHORIZATION, PREFIX_TOKEN + token);

        Map<String, String> body = new HashMap<>();
        body.put("token", token);
        body.put("username", username);
        body.put("message", "has iniciado tu session cone extio");

        response.setContentType(CONTENT_TYPE);
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setStatus(200);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request,
                                              HttpServletResponse response,
                                              AuthenticationException failed)
            throws IOException, ServletException {

        Map<String, String> body = new HashMap<>();

        body.put("message", "Error en la autenticacion, username o passwrod incorrectos ");
        body.put("erro", failed.getMessage());

        response.setStatus(401);
        response.setContentType(CONTENT_TYPE);
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
    }

}
