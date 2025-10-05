package com.example.santiago.handler;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ManejoErrores {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<String> handlerArithmeticException(ArithmeticException e){
        return new ResponseEntity<>("Error: División por 0 no permitida",
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<String> handlerNumberFormatException(NumberFormatException e){
        return new ResponseEntity<>("ERROR : NUMEROS NO VALIDOS", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<String> handlerNullPointerException(NullPointerException e){
        return new ResponseEntity<>("ERROR : valor de variable es nulo", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
