package com.springback.backend.security;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public abstract class SimpleGrantedAuthorityJsonCreator {

 @JsonCreator   
 public SimpleGrantedAuthorityJsonCreator(@JsonProperty("authority") String role){


 }

}

// se usa para que Jackson pueda convertir JSON → objetos de seguridad de Spring
// que es la clase que representa un rol o permiso en Spring Security.
// Cuando veas authority en el JSON, úsalo para crear este objeto.
