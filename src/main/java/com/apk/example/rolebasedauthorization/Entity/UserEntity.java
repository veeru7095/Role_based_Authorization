package com.apk.example.rolebasedauthorization.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roleBased")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email" , nullable = false ,unique = true)
    private String email;

    @Column(name = "password" ,nullable = false)
    private String password;

    @Column(name = "role" ,nullable = false)
    private String role;

}
