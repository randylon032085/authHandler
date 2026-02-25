package com.dylan.project.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExeptionHandler {


    // invalid token exception
    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<?> handleInvalidToken (InvalidTokenException invalidTokenException){

        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), "Invalid Token", invalidTokenException.getMessage());

        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<?> handleUserNameException (UsernameNotFoundException e){

        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), "Invalid Username ", e.getMessage());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UsersNotFoundException.class)
    public ResponseEntity<?> handleUsersNotFoundException (UsersNotFoundException e){

        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), "Users not found ", e.getMessage());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

    }

   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    
}
