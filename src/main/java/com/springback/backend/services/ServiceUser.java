package com.springback.backend.services;

import java.util.List;
import java.util.Optional;

import com.springback.backend.entitties.User;


//aca dejamos el contrado del service del usuario
public interface ServiceUser {

List<User>findAll();

Optional<User>findByUsername(String username); // MÉTODO AGREGADO - BUSCAR USUARIO POR USERNAME

User save(User users);


boolean existsByUsername(String username);



}
