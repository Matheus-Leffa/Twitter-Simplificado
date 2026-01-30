package com.matheusleffa.springsecurity.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_roles")
@Getter
@Setter
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long roleId; //Id's do tipo Long são mais performáticos e práticos de debuggar. Ideal quando esse ID não será exposto publicamente.

    @Column(nullable = false, unique = true, length = 50)
    private String name;



}
