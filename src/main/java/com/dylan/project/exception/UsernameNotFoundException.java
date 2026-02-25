package com.dylan.project.exception;

public class UsernameNotFoundException extends RuntimeException {
    
    public UsernameNotFoundException(String message){

        super(message);
    }
}
