package com.springback.backend.entitties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="proyectos")
public class ProjectTemp {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String descripcion ;

    private String status;

    private Double pagos;

    // RELACIÓN CON USUARIO - AGREGADO PARA SEGURIDAD
    // Cada proyecto pertenece a un usuario específico
    // Esto permite filtrar proyectos por usuario autenticado
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

  // cosntructor 
    public ProjectTemp() {
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public Double getPagos() {
        return pagos;
    }


    public void setPagos(Double pagos) {
        this.pagos = pagos;
    }

    // GETTER Y SETTER PARA USER - AGREGADO PARA RELACIÓN CON USUARIO
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    

}

