package com.matheusleffa.springsecurity.service;

import com.matheusleffa.springsecurity.dtos.CreateUserDTO;
import com.matheusleffa.springsecurity.entities.Role;
import com.matheusleffa.springsecurity.entities.RoleValues;
import com.matheusleffa.springsecurity.entities.User;
import com.matheusleffa.springsecurity.repositories.RoleRepository;
import com.matheusleffa.springsecurity.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void createUser(CreateUserDTO dto){

        Role basicRole = roleRepository.
                findByName(RoleValues.BASIC.name())
                .orElseThrow(()->
                        new ResponseStatusException(
                                HttpStatus.INTERNAL_SERVER_ERROR,
                                "Role Basic not found"
                        )
                );

        var userFromDB = userRepository.findByUsername(dto.username());
        if(userFromDB.isPresent()){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY);
        }

        var user = new User();
        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRoles(Set.of(basicRole));

        userRepository.save(user);
    }

    public List<User> listUsers(){
        return userRepository.findAll();
    }

}
