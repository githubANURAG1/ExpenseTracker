package com.codeOn.expenseTracker.exceptions;

import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler  {

    @ExceptionHandler(BadCredentialsException.class)
    ResponseEntity<Map<String,Object>> handleBadCredential(BadCredentialsException e){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of(
                "Exception:", "Bad Credential "+e
        ));
    }

    @ExceptionHandler(ExpiredJwtException.class)
    ResponseEntity<Map<String,Object>> handleJwtTokenException(BadCredentialsException e){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of(
                "Exception:", "Bad Credential "+e
        ));
    }
}
