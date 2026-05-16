package com.apk.example.rolebasedauthorization.Exceptions;

public class UserNotFound extends  RuntimeException{

    public UserNotFound(String message){
        super(message);
    }

}
