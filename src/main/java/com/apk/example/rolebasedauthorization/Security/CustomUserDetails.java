package com.apk.example.rolebasedauthorization.Security;

import java.util.*;
import com.apk.example.rolebasedauthorization.Entity.UserEntity;
import com.apk.example.rolebasedauthorization.Exceptions.UserNotFound;
import com.apk.example.rolebasedauthorization.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetails implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user=userRepository.findByEmail(username).orElseThrow(
                () -> new UserNotFound(String.format("user not found with email %s",username))
        );

        return new org.springframework.security.core.userdetails.User(

                user.getEmail(),

                user.getPassword(),

                List.of(
                        new SimpleGrantedAuthority(
                                "ROLE_" + user.getRole().toUpperCase()
                        )
                )
        );

    }
}
