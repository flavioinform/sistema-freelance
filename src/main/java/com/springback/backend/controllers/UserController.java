package com.springback.backend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springback.backend.entitties.User;
import com.springback.backend.services.ServiceUser;

import jakarta.validation.Valid;

@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/sistema/users") // Ruta base para todos los endpoints de este controlador
public class UserController {
    
    @Autowired // Inyección de dependencia del servicio
    private ServiceUser service;

    // ===============================
    // ENDPOINT: LISTAR TODOS LOS USUARIOS
    // GET /sistema/users
    // ===============================
    @GetMapping("")
    public List<User> lista(){
        // Llama al service para obtener todos los usuarios
        return service.findAll();
    }

    // ===============================
    // ENDPOINT: CREAR USUARIO
    // POST /sistema/users
    // ===============================
    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody User user, BindingResult result){

        // @RequestBody → Convierte el JSON recibido en un objeto User
        // @Valid → Ejecuta las validaciones definidas en la entidad User
        // BindingResult → Guarda los errores si existen

        // Si hay errores de validación, se devuelven al cliente
        if(result.hasFieldErrors()){
            return validation(result);
        }

        // Si no hay errores, se guarda el usuario y se devuelve 201 CREATED
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.save(user));
    }

    // ===============================
    // ENDPOINT: REGISTRO PUBLICO
    // POST /sistema/users/register
    // ===============================
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody User user, BindingResult result){
    
        try {
            // Se fuerza que el usuario que se registre NO sea admin
            user.setAdmin(false);

            // Reutiliza el método create para no duplicar lógica
            return create(user, result);
        
        } catch (RuntimeException e) {
            // Si ocurre un error en el service (ej: usuario ya existe)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ===============================
    // MÉTODO PRIVADO PARA FORMATEAR ERRORES DE VALIDACIÓN
    // ===============================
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
}