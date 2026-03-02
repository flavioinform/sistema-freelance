package com.springback.backend.services;

import java.util.List;

import com.springback.backend.entitties.User;


//aca dejamos el contrado del service del usuario
public interface ServiceUser {

List<User>findAll();

User save(User users);


boolean existsByUsername(String username);



}
