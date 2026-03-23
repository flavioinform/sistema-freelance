package com.springback.backend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springback.backend.entitties.ProjectTemp;
import com.springback.backend.entitties.User;
import com.springback.backend.services.ServiceProject;
import com.springback.backend.services.ServiceUser;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/proyectos")
public class ProjectControllers {


    @Autowired
    private ServiceProject pService;

    // INYECCIÓN DE SERVICEUSER - AGREGADO PARA OBTENER USUARIO AUTENTICADO
    // Necesario para filtrar proyectos por usuario
    @Autowired
    private ServiceUser service;

    @GetMapping("")
    public List<ProjectTemp> proyectos(){
        // CAMBIO DE SEGURIDAD - FILTRADO POR USUARIO AUTENTICADO
        // Anteriormente: retornaba TODOS los proyectos (pService.findAll())
        // Ahora: solo retorna proyectos del usuario autenticado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // Obtener el username
        
        // Buscar el usuario completo por username
        Optional<User> userOptional = service.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        
        // Retornar solo los proyectos del usuario autenticado
        return pService.findAll(userOptional.get());
    }


     @GetMapping("/{id}")
    public ResponseEntity<?>view(@PathVariable Long id){

       Optional<ProjectTemp>p1=pService.findById(id);
    
        if(p1.isPresent()){

            return ResponseEntity.ok(p1.orElseThrow());
        }
       return ResponseEntity.notFound().build();




    }
        @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody ProjectTemp projecto, BindingResult result){

        // @RequestBody → Convierte el JSON recibido en un objeto ProjectTemp
        // @Valid → Ejecuta las validaciones definidas en la entidad
        // BindingResult → Guarda los errores si existen

        // Si hay errores de validación, se devuelven al cliente
        if(result.hasFieldErrors()){
            return validation(result);
        }

        // CAMBIO DE SEGURIDAD - ASIGNACIÓN AUTOMÁTICA DE USUARIO
        // Anteriormente: no asignaba usuario al proyecto
        // Ahora: asigna automáticamente el usuario autenticado al proyecto creado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Optional<User> userOptional = service.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        projecto.setUser(userOptional.get());

        // Si no hay errores, se guarda el proyecto y se devuelve 201 CREATED
        return ResponseEntity.status(HttpStatus.CREATED).body(pService.save(projecto));
    }
       
  private ResponseEntity<?> validation(BindingResult result){

        // Mapa para guardar errores en formato:
        // "campo" : "mensaje"
        Map<String,String> errors = new HashMap<>();

        // Recorre todos los errores encontrados
        result.getFieldErrors().forEach(err -> {
            errors.put(
                err.getField(),
                " El campo " + err.getField() + " " + err.getDefaultMessage()
            );
        });

        // Devuelve HTTP 400 con los errores en formato JSON
        return ResponseEntity.badRequest().body(errors);
    }

@PutMapping("/{id}")
public ResponseEntity<?>update( @Valid @RequestBody ProjectTemp projecto,BindingResult result,  @PathVariable Long id){

      
       if(result.hasFieldErrors()){
        return validation(result);
    }
   

    Optional<ProjectTemp>projecttoptional=pService.update(id,projecto);
    if(projecttoptional.isPresent()){

        return ResponseEntity.status(HttpStatus.CREATED).body(projecttoptional.orElseThrow());

    }
     return ResponseEntity.notFound().build();

}


@DeleteMapping("/{id}")
public ResponseEntity<?>delete( @PathVariable Long id){
     Optional<ProjectTemp>p1=pService.delete(id);
    
        if(p1.isPresent()){

            
            return ResponseEntity.ok(p1.orElseThrow());
        }
        
       return ResponseEntity.notFound().build();



}







}
