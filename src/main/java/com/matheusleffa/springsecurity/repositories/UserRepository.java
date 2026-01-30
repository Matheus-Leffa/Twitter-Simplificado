package com.matheusleffa.springsecurity.repositories;

import com.matheusleffa.springsecurity.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username); //JPA tem inteligência suficiente para criar sozinho um Select no banco de dados.

}
