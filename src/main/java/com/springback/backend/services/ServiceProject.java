package com.springback.backend.services;

import java.util.List;
import java.util.Optional;

import com.springback.backend.entitties.ProjectTemp;

public interface ServiceProject {


List<ProjectTemp>findAll();


 Optional<ProjectTemp>findById(Long id);
    

ProjectTemp save(ProjectTemp projects);


    
    Optional<ProjectTemp> update(Long id,ProjectTemp projects);

  Optional<ProjectTemp> delete(Long id);
    

boolean existsByTitle(String title);




}
