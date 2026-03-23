package com.springback.backend.services;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springback.backend.entitties.Role;
import com.springback.backend.entitties.User;
import com.springback.backend.repositories.RoleRepository;
import com.springback.backend.repositories.UserRepository;


@Service
public class ServiceUserImpl implements ServiceUser, UserDetailsService {

  
  @Autowired
  private UserRepository usersRepo;
  @Autowired
  private RoleRepository roleRepo;
  @Autowired
  private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
       

    return usersRepo.findAll();

    }


    @Transactional
    @Override
    public User save(User user) {
      if (existsByUsername(user.getUsername())) {
   throw new RuntimeException("usuario ya existe");
}
    
         Optional<Role>optionaROleUser=roleRepo.findByName("ROLE_USER");
         Set<Role>roles=new HashSet<>();
         optionaROleUser.ifPresent(role->roles.add(role));

         if(user.isAdmin()){

                     Optional<Role>optionaROleAdmin=roleRepo.findByName("ROLE_ADMIN");

                                 optionaROleAdmin.ifPresent(role->roles.add(role));

         }

        
         user.setRoles(roles);
         user.setPassword(passwordEncoder.encode(user.getPassword()));


return usersRepo.save(user);

    }

    @Override
    public boolean existsByUsername(String username) {

     return usersRepo.findByUsername(username).isPresent();

     
    }

    // IMPLEMENTACIÓN AGREGADA - BUSCAR USUARIO POR USERNAME
    // Necesario para obtener el usuario completo desde el contexto de seguridad
    @Override
    public Optional<User> findByUsername(String username) {
        return usersRepo.findByUsername(username);
    }

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOptional = usersRepo.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }
        return userOptional.get();
    }

}
