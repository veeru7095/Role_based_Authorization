package com.apk.example.rolebasedauthorization.Controller;

import com.apk.example.rolebasedauthorization.Dto.LoginDto;
import com.apk.example.rolebasedauthorization.Dto.UserDto;
import com.apk.example.rolebasedauthorization.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto){
        return new ResponseEntity<>(userService.register(userDto), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto){
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword())
        );
        return  new ResponseEntity<>("Login successful",HttpStatus.OK);
    }

    @GetMapping("/admin")
    public String admin(){
        return "This is admin dash board";
    }

    @GetMapping("/manager")
    public String manager(){
        return "This is MANAGER dash board";
    }

    @GetMapping("/user")
    public String user(){
        return "This is user dash board";
    }

    @GetMapping("/admin/extend")
    public String extendAdmin(){
        return "This Is Extended admin page";
    }


    @GetMapping("/manager/extend")
    public String extendManager(){
        return "This Is Extended MANAGER page";
    }

    @GetMapping("user/extend")
    public String extendUser(){
        return "This Is Extended USER page";
    }

}
