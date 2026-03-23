package com.springback.backend.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.springback.backend.security.filter.JWTAuthtenticationFIlter;
import com.springback.backend.security.filter.JWTValidationFilter;

@Configuration
public class SpringSecurityConfig {

  // ===============================================================
  // Este Bean expone el AuthenticationManager que Spring Security
  // crea internamente.
  //
  // ¿Por qué lo necesitamos?
  // Porque cuando usamos JWT y un filtro personalizado,
  // la autenticación se ejecuta manualmente.
  //
  // En nuestro JWTAuthenticationFilter llamamos:
  //
  // authenticationManager.authenticate(authToken);
  //
  // Para poder hacer esa llamada manual,
  // necesitamos que el AuthenticationManager esté
  // disponible como Bean en el contexto de Spring.
  //
  // Sin este @Bean:
  // - Spring usaría el AuthenticationManager internamente
  // - Pero nosotros no podríamos acceder a él desde el filtro
  //
  // En resumen:
  // Se define este Bean para poder ejecutar la autenticación
  // manualmente durante el login y luego generar el JWT.
  // ==========

  @Autowired
  private AuthenticationConfiguration authenticationConfiguration;

  @Bean
  AuthenticationManager authenticationManager() throws Exception {

    return authenticationConfiguration.getAuthenticationManager();

  }

  @Bean
  PasswordEncoder passwordEncoder() {

    return new BCryptPasswordEncoder();

  }

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    // se puede automatizar aun mas con unfor , inyectar service , para establecer
    // esta seguridad, se puede harcodea las rutas many to many en nuestra db

    return http.authorizeHttpRequests((authz) -> authz
        // --- Usuarios ---
      .requestMatchers("/").permitAll()
    .requestMatchers("/login").permitAll()
        .requestMatchers(HttpMethod.GET, "/sistema/users").hasRole("ADMIN")
        .requestMatchers(HttpMethod.POST, "/sistema/users/register").permitAll()
        .requestMatchers(HttpMethod.POST, "/sistema/users").hasRole("ADMIN")
        // --- Proyectos ---
        .requestMatchers(HttpMethod.GET, "/proyectos", "/proyectos/{id}").hasAnyRole("ADMIN", "USER")
        .requestMatchers(HttpMethod.POST, "/proyectos").hasAnyRole("ADMIN", "USER")
        .requestMatchers(HttpMethod.PUT, "/proyectos/{id}").hasAnyRole("ADMIN", "USER")
        .requestMatchers(HttpMethod.DELETE, "/proyectos/{id}").hasRole("ADMIN")

        .anyRequest()
        .authenticated()).addFilter(new JWTAuthtenticationFIlter(authenticationManager()))
        .addFilter(new JWTValidationFilter(authenticationManager()))
        .csrf(config -> config.disable())
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).build();

  }

  // igual revisar manaa
  @Bean
  CorsConfigurationSource corsConfigurationSource() {

    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOriginPatterns(Arrays.asList("*"));
    config.setAllowedMethods(Arrays.asList("GET", "POST", "DELETE", "PUT"));
    config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
    config.setAllowCredentials(true);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);

    return source;
  }

  @Bean
  FilterRegistrationBean<CorsFilter> corsFIlter() {

    FilterRegistrationBean<CorsFilter> corsBean = new FilterRegistrationBean<>(
        new CorsFilter(corsConfigurationSource()));

    corsBean.setOrder(Ordered.HIGHEST_PRECEDENCE);

    return corsBean;
  }

}
