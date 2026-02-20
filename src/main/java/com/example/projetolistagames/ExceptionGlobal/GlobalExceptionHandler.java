package com.example.projetolistagames.ExceptionGlobal;

import com.example.projetolistagames.Repository.UserNotFoundException;
import com.example.projetolistagames.Repository.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidation(ValidationException ex) {
                String mensagemCompleta = "Erro de validação: " + ex.getMessage() + "Verifique os campos enviados";
        ErrorResponse error = new ErrorResponse(mensagemCompleta);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}