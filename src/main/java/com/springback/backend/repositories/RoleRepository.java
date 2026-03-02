package com.springback.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springback.backend.entitties.Role;

public interface RoleRepository extends JpaRepository <Role,Long>{

//ene seste caso para hacer la busquedad del nombre del rol mas facil 
    Optional<Role>findByName(String name);

}
