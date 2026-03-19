package com.banco.exception;

import com.banco.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;

@ControllerAdvice // interpreta el exception
public class GlobalExceptionHandler {

    @ExceptionHandler(CaracterFaltante.class)// define cual exception maneja
    public ResponseEntity<String> handleCaracterFaltante (CaracterFaltante caracterFaltante){ //parametro
        return new ResponseEntity<>(caracterFaltante.getMessage(), HttpStatus.BAD_REQUEST); //status CODE
    }
}
