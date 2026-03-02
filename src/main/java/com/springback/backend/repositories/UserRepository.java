package com.springback.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springback.backend.entitties.User;

public interface UserRepository extends JpaRepository<User,Long> {


//para hacer la busquedad mas facil al momento de buscarlo , como consulta 
Optional<User>findByUsername(String username);


}
