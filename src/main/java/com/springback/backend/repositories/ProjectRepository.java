package com.springback.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springback.backend.entitties.ProjectTemp;

public interface ProjectRepository extends JpaRepository <ProjectTemp,Long>{


    Optional<ProjectTemp>findByTitle(String title);
   




}
