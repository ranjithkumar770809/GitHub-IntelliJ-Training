package com.example.demo.exception;

import com.example.demo.dto.APIErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIErrorResponse> HandleResourceNotFound(ResourceNotFoundException exception)
    {
        APIErrorResponse responce = new APIErrorResponse(exception.getMessage(),404 );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responce);
    }
}
