package com.apk.example.rolebasedauthorization.Service;

import com.apk.example.rolebasedauthorization.Dto.UserDto;
import com.apk.example.rolebasedauthorization.Entity.UserEntity;
import com.apk.example.rolebasedauthorization.Repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDto register(UserDto userDto){
        UserEntity user=modelMapper.map(userDto , UserEntity.class);
        user.setRole(user.getRole().toUpperCase());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        UserEntity savedUser=userRepository.save(user);
        return modelMapper.map(savedUser , UserDto.class);
    }

}
