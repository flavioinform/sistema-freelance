package com.springback.backend.services;

import java.util.List;
import java.util.Optional;

import com.springback.backend.entitties.ProjectTemp;
import com.springback.backend.entitties.User;

public interface ServiceProject {


List<ProjectTemp>findAll(User user); // MÉTODO MODIFICADO - FILTRAR PROYECTOS POR USUARIO

List<ProjectTemp>findByUserId(Long userId); // MÉTODO AGREGADO - FILTRAR PROYECTOS POR USUARIO

 Optional<ProjectTemp>findById(Long id);
    

ProjectTemp save(ProjectTemp projects);


    
    Optional<ProjectTemp> update(Long id,ProjectTemp projects);

  Optional<ProjectTemp> delete(Long id);
    

boolean existsByTitle(String title);




}
