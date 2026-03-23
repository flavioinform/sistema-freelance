package com.springback.backend.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springback.backend.entitties.ProjectTemp;

public interface ProjectRepository extends JpaRepository <ProjectTemp,Long>{


    Optional<ProjectTemp>findByTitle(String title);
    Optional<ProjectTemp>findById(Long id);
    List<ProjectTemp>findByUserId(Long userId); // MÉTODO AGREGADO - CONSULTA POR USUARIO
   




}
