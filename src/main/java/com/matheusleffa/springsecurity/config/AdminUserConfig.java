package com.matheusleffa.springsecurity.config;

import com.matheusleffa.springsecurity.entities.Role;
import com.matheusleffa.springsecurity.entities.RoleValues;
import com.matheusleffa.springsecurity.entities.User;
import com.matheusleffa.springsecurity.repositories.RoleRepository;
import com.matheusleffa.springsecurity.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Set;

@Configuration
public class AdminUserConfig implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;


    public AdminUserConfig(RoleRepository roleRepository, UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @Transactional
    public void run(String... args) throws Exception {

        Role roleAdmin = roleRepository
                .findByName(RoleValues.ADMIN.name())
                .orElseGet(()-> {
                    Role role = new Role();
                    role.setName(RoleValues.ADMIN.name());
                    return roleRepository.save(role);
                });

        var userAdmin = userRepository.findByUsername("admin");

        userAdmin.ifPresentOrElse(
                user -> { System.out.println("admin já existe");
                },
                () -> {
                    var user = new User();
                    user.setUsername("admin");
                    user.setPassword(passwordEncoder.encode("123"));
                    user.setRoles(Set.of(roleAdmin));
                    userRepository.save(user);
                }
        );
    }
}