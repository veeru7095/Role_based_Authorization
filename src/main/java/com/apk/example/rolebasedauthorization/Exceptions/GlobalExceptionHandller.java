package com.apk.example.rolebasedauthorization.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandller {

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<String> handleUserNotFound(Exception ex){
        return new ResponseEntity<String>(ex.getMessage() , HttpStatus.CONFLICT);
    }

}
