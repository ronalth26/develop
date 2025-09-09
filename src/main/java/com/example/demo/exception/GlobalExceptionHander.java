package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionHander {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handlerBadRequest(BadRequestException badRequestException){
                Map<String,Object> body=new LinkedHashMap<>();
                body.put("time stop",LocalDateTime.now().toLocalDate().toString());
                body.put("status", HttpStatus.BAD_REQUEST.value());
                body.put("error","mala posicion");
                body.put("mensaje",badRequestException.getMessage());

                return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);

    }
}
