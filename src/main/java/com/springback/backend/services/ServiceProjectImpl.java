package com.springback.backend.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springback.backend.entitties.ProjectTemp;
import com.springback.backend.entitties.User;
import com.springback.backend.repositories.ProjectRepository;


@Service
public class ServiceProjectImpl implements ServiceProject {


    @Autowired
    private ProjectRepository proyectos;


    @Transactional(readOnly = true)
    @Override
    public List<ProjectTemp> findAll(User user) {

    if(user.isAdmin()){
        return proyectos.findAll();
    }

    return proyectos.findByUserId(user.getId());
}
    // IMPLEMENTACIÓN AGREGADA - FILTRAR PROYECTOS POR USUARIO
    // Permite que cada usuario solo vea sus propios proyectos
    @Transactional(readOnly = true)
    @Override
    public List<ProjectTemp> findByUserId(Long userId) {
        return proyectos.findByUserId(userId);
    }

    @Transactional
    @Override
    public ProjectTemp save(ProjectTemp projects) {

           if (existsByTitle(projects.getTitle())) {
        throw new RuntimeException("Ya existe un proyecto con ese título");
    }
    

        return proyectos.save(projects);
    }


    @Override
    public boolean existsByTitle(String title) {
   
    return proyectos.findByTitle(title).isPresent();

    }

    @Override
    public Optional<ProjectTemp> findById(Long id) {
    
   return proyectos.findById(id);


    }

    @Override
    public Optional<ProjectTemp> update(Long id, ProjectTemp projects) {

        Optional<ProjectTemp>p1=proyectos.findById(id);

        if(p1.isPresent()){

            ProjectTemp p=p1.orElseThrow();

            p.setTitle(projects.getTitle());
            p.setDescripcion(projects.getDescripcion());
            p.setStatus(projects.getStatus());
            p.setPagos(projects.getPagos());
            return Optional.of(proyectos.save(p));
        }

        return p1;
    
    }

    @Override
    public Optional<ProjectTemp> delete(Long id) {
   
            Optional<ProjectTemp>p1=proyectos.findById(id);
         
            p1.ifPresent(p->{

                proyectos.delete(p);
            });

            return p1;

    }

}
