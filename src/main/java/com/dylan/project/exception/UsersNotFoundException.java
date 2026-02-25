package com.dylan.project.exception;

public class UsersNotFoundException extends RuntimeException{
    
    public UsersNotFoundException (String message){

        super(message);
    }
}
