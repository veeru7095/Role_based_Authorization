package com.apk.example.rolebasedauthorization;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RoleBasedAuthorizationApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoleBasedAuthorizationApplication.class, args);
    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
