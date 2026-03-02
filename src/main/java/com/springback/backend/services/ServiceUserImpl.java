package com.springback.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springback.backend.entitties.Role;
import com.springback.backend.entitties.User;
import com.springback.backend.repositories.RoleRepository;
import com.springback.backend.repositories.UserRepository;


@Service
public class ServiceUserImpl implements ServiceUser {

  
  @Autowired
  private UserRepository usersRepo;
  @Autowired
  private RoleRepository roleRepo;

    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
       

    return usersRepo.findAll();

    }


    @Transactional
    @Override
    public User save(User user) {
    
         Optional<Role>optionaROleUser=roleRepo.findByName("ROLE_USER");
         List<Role>roles=new ArrayList<>();
         optionaROleUser.ifPresent(role->roles.add(role));

         if(user.isAdmin()){

                     Optional<Role>optionaROleAdmin=roleRepo.findByName("ROLE_ADMIN");

                                 optionaROleAdmin.ifPresent(role->roles.add(role));

         }
         user.setRoles(roles);

          if (existsByUsername(user.getUsername())) {
       throw new RuntimeException("usuario ya existe");
}

return usersRepo.save(user);

    }

    @Override
    public boolean existsByUsername(String username) {

     return usersRepo.findByUsername(username).isPresent();

     
    }

}
